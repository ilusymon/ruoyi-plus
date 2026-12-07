import assert from 'node:assert/strict'
import { readFile } from 'node:fs/promises'
import test from 'node:test'
import { runInNewContext } from 'node:vm'
import { transformWithEsbuild } from 'vite'
import { createMemoryHistory, createRouter } from 'vue-router'

async function loadTypescript(path, mocks = {}) {
  const source = await readFile(new URL(`../${path}`, import.meta.url), 'utf8')
  const { code } = await transformWithEsbuild(source, path, {
    format: 'cjs',
    define: { 'import.meta.env.VITE_APP_TITLE': '"Test"' },
  })
  const module = { exports: {} }
  runInNewContext(code, {
    module,
    exports: module.exports,
    window: { existLoading: true },
    require: (id) => {
      assert.ok(Object.hasOwn(mocks, id), `Unexpected import: ${id}`)
      return mocks[id]
    },
  })
  return module.exports
}

const { resolveLoginNavigateTarget } = await loadTypescript(
  'src/views/login/utils/loginUtils.ts'
)
const { beforeEach } = await loadTypescript('src/router/routerInterceptor.ts', {
  'element-plus': {},
  '@/utils/loading': {},
  '@/utils/auth': { getToken: () => undefined },
  '@/utils/validate': {},
  '@/store/modules/user.ts': {},
  '@/store/modules/permission': {},
  '@/utils/service/index.ts': {},
  nprogress: { configure() {}, start() {} },
})
const router = createRouter({
  history: createMemoryHistory(),
  routes: [{ path: '/:pathMatch(.*)*', component: {} }],
})
let guard
beforeEach({ beforeEach: (callback) => (guard = callback) })

for (const url of [
  '/system/user',
  '/system/user?userId=42',
  '/system/user?userId=42&name=%E5%BC%A0%E4%B8%89',
  '/system/user?q=a%3Fb%26c%3Dd%23e%25f&tag=a&tag=b&flag&empty=#details',
  '/system/user?redirect=%2Fnested#%E8%AF%A6%E6%83%85',
]) {
  test(`login round trip preserves ${url}`, () => {
    const destination = router.resolve(url)
    let loginTarget
    guard(destination, router.resolve('/'), (target) => (loginTarget = target))
    const loginRoute = router.resolve(router.resolve(loginTarget).fullPath)
    assert.equal(loginRoute.path, '/login')
    const restored = router.resolve(
      resolveLoginNavigateTarget(loginRoute.query, router)
    )
    assert.equal(restored.path, destination.path)
    assert.deepEqual(restored.query, destination.query)
    assert.equal(restored.hash, destination.hash)
  })
}

test('legacy login links retain extra query parameters', () => {
  const loginRoute = router.resolve('/login?redirect=/system/user&userId=42')
  const restored = router.resolve(
    resolveLoginNavigateTarget(loginRoute.query, router)
  )
  assert.equal(restored.fullPath, '/system/user?userId=42')
})

test('missing, invalid or external redirects fall back to home', () => {
  for (const redirect of [
    undefined,
    null,
    '',
    ['/', '/admin'],
    'https://example.com',
    '//example.com',
  ]) {
    const target = resolveLoginNavigateTarget({ redirect }, router)
    assert.equal(target.path, '/')
    assert.deepEqual(Object.keys(target.query), [])
  }
})

test('login and registration remain accessible without a token', () => {
  for (const path of ['/login', '/register']) {
    let result = 'not called'
    guard(
      router.resolve(path),
      router.resolve('/'),
      (target) => (result = target)
    )
    assert.equal(result, undefined)
  }
})

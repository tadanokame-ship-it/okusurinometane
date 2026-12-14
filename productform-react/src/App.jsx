import { useEffect, useMemo, useState } from 'react'
import './App.css'

const PRODUCT_LIST_API_URL = '/api/product-list'
const PRODUCT_MANAGEMENT_API_URL = '/api/product-management'
const PRODUCT_REGISTRATION_API_URL = '/api/product-registration'
const AUTH_STATUS_URL = '/api/auth/status'
const LOGIN_URL = '/api/login'
const LOGOUT_URL = '/api/logout'

function Header({ auth, onLogout, loginOnly = false }) {
  return (
    <header className="topbar">
      <a className="brand" href="/product-list" style={{ fontSize: '32px' }}>💊おくすりのめたね</a>
      {!loginOnly && (
        <nav className="nav">
          <a href="/product-list">服用記録一覧</a>
          {auth.isAdmin && <a href="/product-management">記録管理</a>}
          {!auth.authenticated && <a href="/login">ログイン</a>}
          {!auth.authenticated && <span className="login-status">未ログイン状態</span>}
          {auth.authenticated && (
            <form onSubmit={onLogout}>
              <span className="login-status">{auth.username} でログイン中</span>
              <button type="submit">ログアウト</button>
            </form>
          )}
        </nav>
      )}
    </header>
  )
}

function LoginPage({ auth }) {
  const params = new URLSearchParams(window.location.search)
  const hasLogout = params.has('logout')
  const [loginError, setLoginError] = useState(false)

  const login = async (event) => {
    event.preventDefault()
    setLoginError(false)

    const formData = new FormData(event.currentTarget)
    const body = new URLSearchParams(formData)

    try {
      const response = await fetch(LOGIN_URL, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded',
        },
        credentials: 'include',
        body,
      })

      if (!response.ok) {
        setLoginError(true)
        return
      }

      window.location.href = '/product-list'
    } catch {
      setLoginError(true)
    }
  }

  return (
    <>
      <Header auth={auth} loginOnly />
      <main className="container narrow">
        <section className="page-head">
          <h1>ログイン</h1><br />
          <p>ユーザー名とパスワードを入力してください。</p>
        </section>

        <form className="form" onSubmit={login}>
          {loginError && <p className="alert">ユーザー名またはパスワードが違います。</p>}
          {hasLogout && <p className="notice">ログアウトしました。</p>}

          <label>
            ユーザー名
            <input name="username" autoComplete="username" placeholder="ユーザー名を入力してください" required />
          </label>

          <label>
            パスワード
            <input
              name="password"
              type="password"
              autoComplete="current-password"
              placeholder="パスワードを入力してください"
              required
            />
          </label>

          <button type="submit">ログイン</button>
        </form>
      </main>
    </>
  )
}

function ProductList({ products, loading }) {
  if (loading) {
    return <p className="empty">記録を読み込み中です。</p>
  }

  if (products.length === 0) {
    return <p className="empty">表示できる記録はまだありません。</p>
  }

  return (
    <section className="grid">
      {products.map((product, index) => (
          <article className="product-card" key={product.id} style={index === 0 ? { backgroundColor: '#fff0f5', border: '2px solid #e88bb0' } : {}}>
            <h2>{product.recordDate}</h2>

            <p>
              <span>朝の服用：</span>
              <span style={{ color: product.morningTaken === 1 ? '#d64545' : '#3b6fd4', fontWeight: 'bold' , fontSize: '20px' }}>{product.morningTaken === 1 ? '◎' : '×'}</span>
            </p>
            <p>
              <span>昼の服用：</span>
              <span style={{ color: product.noonTaken === 1 ? '#d64545' : '#3b6fd4', fontWeight: 'bold' , fontSize: '20px' }}>{product.noonTaken === 1 ? '◎' : '×'}</span>
            </p>
            <p>
              <span>夜の服用：</span>
              <span style={{ color: product.nightTaken ? '#d64545' : '#3b6fd4', fontWeight: 'bold' , fontSize: '20px' }}>{product.nightTaken ? '◎' : '×'}</span>
            </p>
            <p>
              <strong>メモ：</strong>
              {product.memo || 'メモはありません'}
            </p>
          </article>
          ))}
    </section>
  )
}

function ProductManagement({ products, loading, onTogglePublished , onDelete}) {
  if (loading) {
    return <p className="empty">記録を読み込み中です。</p>
  }

  if (products.length === 0) {
    return <p className="empty">管理できる記録はまだありません。</p>
  }

  return (
    <table>
      <thead>
        <tr>
          <th>記録ID</th>
          <th>日付</th>
          <th>朝の服用</th>
          <th>昼の服用</th>
          <th>夜の服用</th>
          <th></th>
        </tr>
      </thead>
      <tbody>
        {products.map((product) => (
          <tr key={product.id}>
            <td>{product.id}</td>
            <td>{product.recordDate}</td>
            <td style={{ color: product.morningTaken === 1 ? '#d64545' : '#3b6fd4', fontWeight: 'bold' , fontSize: '20px' }}>{product.morningTaken === 1 ? '◎' : '×'}</td>
            <td style={{ color: product.noonTaken === 1 ? '#d64545' : '#3b6fd4', fontWeight: 'bold' , fontSize: '20px' }}>{product.noonTaken === 1 ? '◎' : '×'}</td>
            <td style={{ color: product.nightTaken ? '#d64545' : '#3b6fd4', fontWeight: 'bold' , fontSize: '20px' }}>{product.nightTaken ? '◎' : '×'}</td>
            <td>
              <button type="button" onClick={() => onTogglePublished(product)}>
                {product.nightTaken ? '×にする' : '◎にする'}
              </button>

              <button type="button" style={{ marginLeft: '80px' }} onClick={() => onDelete(product)}>削除</button>

            </td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}

function ProductRegistration({ onCreated }) {
  const [form, setForm] = useState({
    recordDate: '',
    morningTaken: false,
    noonTaken: false,
    nightTaken: false,
    memo: '',
  })
  const [submitting, setSubmitting] = useState(false)

  const updateForm = (event) => {
    const { name, value, type, checked } = event.target
    setForm((current) => ({
      ...current,
      [name]: type === 'checkbox' ? checked : value,
    }))
  }

  const submitProduct = async (event) => {
    event.preventDefault()
    setSubmitting(true)

    await onCreated({
      recordDate: form.recordDate,
      morningTaken: Number(form.morningTaken),
      noonTaken: Number(form.noonTaken),
      nightTaken: form.nightTaken,
      memo: form.memo,
    })

    setSubmitting(false)
  }

  return (
    <form className="form" onSubmit={submitProduct}>
      <label>
        日付
        <input
            type="date"
          name="recordDate"
          value={form.recordDate}
          onChange={updateForm}
          required
        />
      </label>

      <label className="check">
        <input
            name="morningTaken"
            type="checkbox"
            checked={form.morningTaken}
            onChange={updateForm}
        />
        朝の服用 のめた
      </label>

      <label className="check">
        <input
            name="noonTaken"
            type="checkbox"
            checked={form.noonTaken}
            onChange={updateForm}
        />
        昼の服用 のめた
      </label>

      <label className="check">
        <input
          name="nightTaken"
          type="checkbox"
          checked={form.nightTaken}
          onChange={updateForm}
        />
        夜の服用 のめた
      </label>

      <label>
        メモ
        <textarea
            name="memo"
            value={form.memo}
            onChange={updateForm}
            placeholder="メモを入力してください"
        />
      </label>

      <button type="submit" disabled={submitting}>
        {submitting ? '登録中...' : '登録する'}
      </button>
    </form>
  )
}

function AccessDeniedPage({ auth, onLogout }) {
  return (
    <>
      <Header auth={auth} onLogout={onLogout} />
      <main className="container narrow">
        <section className="page-head">
          <p className="alert">記録管理、記録登録には管理者ユーザーでのログインが必要です。</p>
        </section>

        <div className="actions">
          <a className="button" href="/product-list">服用記録一覧へ戻る</a>
          {auth.authenticated && (
            <form onSubmit={onLogout}>
              <button type="submit">ログアウト</button>
            </form>
          )}
        </div>
      </main>
    </>
  )
}

function App() {
  const [auth, setAuth] = useState({
    authenticated: false,
    username: null,
    isAdmin: false,
  })
  const [products, setProducts] = useState([])
  const [message, setMessage] = useState('')
  const [loading, setLoading] = useState(true)
  const [accessDenied, setAccessDenied] = useState(false)
  const path = window.location.pathname
  const adminOnlyPage = path === '/product-management' || path === '/product-registration'

  const pageTitle = useMemo(() => {
    if (path === '/product-management') {
      return '記録管理'
    }

    if (path === '/product-registration') {
      return '記録登録'
    }

    return '服用記録一覧'
  }, [path])

  const loadAuth = async () => {
    const guestAuth = {
      authenticated: false,
      username: null,
      isAdmin: false,
    }

    try {
      const response = await fetch(AUTH_STATUS_URL, {
        credentials: 'include',
      })

      if (!response.ok) {
        setAuth(guestAuth)
        return guestAuth
      }

      const currentAuth = await response.json()
      setAuth(currentAuth)
      return currentAuth
    } catch {
      setAuth(guestAuth)
      return guestAuth
    }
  }

  const denyUnauthorizedPage = (currentAuth) => {
    if (!adminOnlyPage) {
      setAccessDenied(false)
      return false
    }

    if (!currentAuth.isAdmin) {
      setAccessDenied(true)
      return true
    }

    setAccessDenied(false)
    return false
  }

  const loadProducts = async () => {
    setLoading(true)
    setMessage('')

    try {
      const url = path === '/product-management' ? PRODUCT_MANAGEMENT_API_URL : PRODUCT_LIST_API_URL
      const response = await fetch(url, {
        credentials: 'include',
      })

      if (response.status === 401 || response.status === 403) {
        throw new Error('記録管理には管理者ログインが必要です。')
      }

      if (!response.ok) {
        throw new Error(`服用記録一覧の取得に失敗しました。status: ${response.status}`)
      }

      setProducts(await response.json())
    } catch (error) {
      if (error instanceof TypeError) {
        setMessage('Spring Boot APIに接続できません。バックエンドが起動しているか確認してください。')
        return
      }

      setMessage(error.message)
    } finally {
      setLoading(false)
    }
  }

  const createProduct = async (product) => {
    setMessage('')

    try {
      const response = await fetch(PRODUCT_REGISTRATION_API_URL, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        credentials: 'include',
        body: JSON.stringify(product),
      })

      if (response.status === 401 || response.status === 403) {
        throw new Error('記録登録には管理者ログインが必要です。')
      }

      if (!response.ok) {
        throw new Error(`記録登録に失敗しました。status: ${response.status}`)
      }

      window.location.href = '/product-management'
    } catch (error) {
      if (error instanceof TypeError) {
        setMessage('Spring Boot APIに接続できません。バックエンドが起動しているか確認してください。')
        return
      }

      setMessage(error.message)
    }
  }

  const togglePublished = async (product) => {
    setMessage('')

    try {
      const action = product.nightTaken ? 'hide' : 'publish'
      const response = await fetch(`${PRODUCT_MANAGEMENT_API_URL}/${product.id}/${action}`, {
        method: 'POST',
        credentials: 'include',
      })

      if (response.status === 401 || response.status === 403) {
        throw new Error('夜の服用の切り替えには管理者ログインが必要です。')
      }

      if (!response.ok) {
        throw new Error(`公開状態の更新に失敗しました。status: ${response.status}`)
      }

      await loadProducts()
    } catch (error) {
      if (error instanceof TypeError) {
        setMessage('Spring Boot APIに接続できません。バックエンドが起動しているか確認してください。')
        return
      }

      setMessage(error.message)
    }
  }

  const deleteProduct = async (product) => {
    setMessage('')
    try {
      const response = await fetch(`${PRODUCT_MANAGEMENT_API_URL}/${product.id}`, {
        method: 'DELETE',
        credentials: 'include',
      })
      if (!response.ok) {
        throw new Error(`削除に失敗しました。status: ${response.status}`)
      }
      await loadProducts()
    } catch (error) {
      setMessage(error.message)
    }
  }

  const logout = async (event) => {
    event.preventDefault()

    try {
      await fetch(LOGOUT_URL, {
        method: 'POST',
        credentials: 'include',
      })
    } finally {
      window.location.href = '/login?logout'
    }
  }

  useEffect(() => {
    const initializePage = async () => {
      const currentAuth = await loadAuth()

      if (path === '/login' || denyUnauthorizedPage(currentAuth)) {
        return
      }

      if (path !== '/product-registration') {
        await loadProducts()
      }
    }

    initializePage()
  }, [path])

  if (path === '/login') {
    return <LoginPage auth={auth} />
  }

  if (accessDenied) {
    return <AccessDeniedPage auth={auth} onLogout={logout} />
  }

  return (
    <>
      <Header auth={auth} onLogout={logout} />
      <main className={path === '/product-registration' ? 'container narrow' : 'container'}>
        <section className={`page-head ${path === '/product-management' ? 'row' : ''}`}>
          {path === '/product-management' ? (
            <>
              <div>
                <h1>{pageTitle}</h1>
                <p>記録情報を管理するページです。夜の服用を切り替えることができます。</p>

              </div>
              <a className="button" href="/product-registration">記録を登録する</a>
            </>
          ) : path === '/product-registration' ? (
            <div>
              <h1>{pageTitle}</h1>
              <p>記録を登録することができるページです。</p>
            </div>
          ) : (
            <div>
              <h1>{pageTitle}</h1>
              <p>服用記録一覧の公開ページです。</p>
            </div>
          )}
        </section>

        {message && <p className="alert">{message}</p>}

        {path === '/product-registration' ? (
          <ProductRegistration onCreated={createProduct} />
        ) : path === '/product-management' ? (
          <ProductManagement products={products} loading={loading} onTogglePublished={togglePublished} onDelete={deleteProduct}/>
        ) : (
          <ProductList products={products} loading={loading} />
        )}
      </main>
    </>
  )
}

export default App

import axios from 'axios'
import { useState, useEffect } from 'react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from './components/ui/card'
import { Button } from './components/ui/button'

function App() {
  const [count, setCount] = useState(0)
  const [isDark, setIsDark] = useState(true) // Default to dark since HTML has dark class
  const [helloResponse, setHelloResponse] = useState<string>('')
  const [helloError, setHelloError] = useState<string>('')
  const [isLoadingHello, setIsLoadingHello] = useState(false)

  useEffect(() => {
    // Check current theme on mount
    const hasDarkClass = document.documentElement.classList.contains('dark')
    setIsDark(hasDarkClass)
  }, [])

  const toggleTheme = () => {
    const newIsDark = !isDark
    setIsDark(newIsDark)
    
    if (newIsDark) {
      document.documentElement.classList.add('dark')
    } else {
      document.documentElement.classList.remove('dark')
    }
  }

  const fetchHello = async () => {
    setIsLoadingHello(true)
    setHelloError('')

    try {
      const response = await axios.get('/api/hello')
      setHelloResponse(JSON.stringify(response.data, null, 2))
    } catch (error) {
      setHelloResponse('')
      if (axios.isAxiosError(error)) {
        if (error.response?.status === 401) {
          window.location.href = '/auth/login'
          return
        }
        setHelloError(error.message)
      } else {
        setHelloError('Failed to fetch response.')
      }
    } finally {
      setIsLoadingHello(false)
    }
  }

  const logout = () => {
    window.location.href = '/auth/logout'
  }

  return (
    <div className="min-h-screen flex items-center justify-center p-4 relative">
      {/* Theme Switcher - Right Upper Corner */}
      <Button 
        variant="outline" 
        onClick={toggleTheme} 
        className="absolute top-4 right-4 px-4"
      >
        {isDark ? '☀️' : '🌙'}
      </Button>
      
      <div className="space-y-6">
        <Card className="max-w-sm">
          <CardHeader>
            <CardTitle>Project Overview</CardTitle>
            <CardDescription>
              Track progress and recent activity for your Vite app.
            </CardDescription>
          </CardHeader>
          <CardContent>
            Your design system is ready. Start building your next component.
          </CardContent>
        </Card>
        
        <Button variant="outline" className="w-full" onClick={() => setCount(count + 1)}>
          Count is {count}
        </Button>

        <Button variant="outline" className="w-full" onClick={fetchHello} disabled={isLoadingHello}>
          {isLoadingHello ? 'Loading...' : 'Fetch Hello'}
        </Button>

        <Button variant="outline" className="w-full" onClick={logout}>
          Logout
        </Button>

        <div className="min-h-16 w-full rounded-md border border-border bg-card p-4 text-sm whitespace-pre-wrap break-all">
          {helloError || helloResponse || 'API response will appear here.'}
        </div>
      </div>
    </div>
  )
}

export default App

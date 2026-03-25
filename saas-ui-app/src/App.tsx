import { useState, useEffect } from 'react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from './components/ui/card'
import { Button } from './components/ui/button'

function App() {
  const [count, setCount] = useState(0)
  const [isDark, setIsDark] = useState(true) // Default to dark since HTML has dark class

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
      </div>
    </div>
  )
}

export default App

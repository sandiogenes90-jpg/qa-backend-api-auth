const express = require('express')
const bodyParser = require('body-parser')

const app = express()
app.use(bodyParser.json())

app.post('/login', (req, res) => {
  const { email, password } = req.body

  if (email === 'test@test.com' && password === '123456') {
    return res.status(200).json({
      token: 'fake-jwt-token-123'
    })
  }

  return res.status(401).json({
    error: 'invalid credentials'
  })
})

app.listen(3000, () => {
  console.log('Fake API rodando em http://localhost:3000')
})


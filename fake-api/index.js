const express = require('express');
const app = express();

app.use(express.json());

app.post('/auth', (req, res) => {
  res.json({
    token: "fake-jwt-token"
  });
});

app.listen(3000, () => {
  console.log('Fake Auth API running on port 3000');
});


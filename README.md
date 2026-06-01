# Validator Service

API REST para validar documentos (CPF, CNPJ, SSN) via HTTP.

## Iniciar

```bash
mvn spring-boot:run
```

Acesse: http://localhost:8080/swagger-ui.html

## Exemplos de Uso

### cURL - POST

```bash
curl -X POST http://localhost:8080/api/v1/validacao/documento \
  -H "Content-Type: application/json" \
  -d '{"tipo":"CPF","numero":"12345678901"}'
```

### cURL - GET

```bash
curl "http://localhost:8080/api/v1/validacao/documento?tipo=CNPJ&numero=12345678000199"
```

### JavaScript/Fetch

```javascript
const response = await fetch('http://localhost:8080/api/v1/validacao/documento', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ tipo: 'CPF', numero: '12345678901' })
});

const data = await response.json();
console.log(data);
```

### Python

```python
import requests

response = requests.post(
    'http://localhost:8080/api/v1/validacao/documento',
    json={'tipo': 'CPF', 'numero': '12345678901'}
)

print(response.json())
```

### Node.js

```javascript
const axios = require('axios');

const response = await axios.post(
  'http://localhost:8080/api/v1/validacao/documento',
  { tipo: 'CPF', numero: '12345678901' }
);

console.log(response.data);
```

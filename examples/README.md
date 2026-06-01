# Exemplos de Consumidores do Validator Service

Este diretório contém exemplos de como consumir o serviço de validação de documentos em diferentes tecnologias e linguagens.

## 📁 Estrutura

```
examples/
├── nodejs-client/      # Cliente Node.js
├── python-client/      # Cliente Python
└── web-client/         # Cliente Web (HTML/JS)
```

## 🚀 Objetivo

Demonstrar que o serviço de validação, seguindo os princípios de **Arquitetura Orientada a Serviços (SOA)**, pode ser consumido por qualquer tecnologia ou plataforma através de HTTP.

## 🎯 Princípios SOA Demonstrados

### 1. **Reutilização Ampla**
O mesmo serviço é reutilizado por:
- Node.js
- Python
- Web (JavaScript)
- Potencialmente qualquer outra linguagem

### 2. **Interoperabilidade Multiplataforma**
- JavaScript/Node.js
- Python
- Web Browsers
- Qualquer cliente HTTP

### 3. **Contrato Estável**
- DTOs bem definidos via JSON
- Versão na URL (`/api/v1/`)
- Documentação via OpenAPI/Swagger

### 4. **Ocultação de Complexidade**
- Consumidores não precisam conhecer:
  - Implementação interna (Java, Spring)
  - Biblioteca validator-core
  - Detalhes de validação
- Apenas a interface REST

### 5. **Autonomia Operacional**
- Serviço independente
- Pode ser escalado isoladamente
- Pode ser gerenciado separadamente

## 🛠️ Como Usar

### 1. Iniciar o Validator Service

```bash
cd /Users/igorcosta/Faculdade/refatoracao/validator-service
mvn spring-boot:run
```

O serviço estará disponível em: http://localhost:8080

### 2. Usar Cliente Node.js

```bash
cd nodejs-client
npm install
npm start
```

### 3. Usar Cliente Python

```bash
cd python-client
pip install -r requirements.txt
python client.py
```

### 4. Usar Cliente Web

Abra em navegador:
```
file:///Users/igorcosta/Faculdade/refatoracao/examples/web-client/index.html
```

Ou via servidor HTTP:
```bash
cd web-client
python -m http.server 3000
# Acesse http://localhost:3000
```

## 📚 Documentação da API

Após iniciar o serviço, acesse:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api/v1/api-docs

## 🔗 Endpoints

### Validar Documento (POST)
```bash
POST /api/v1/validacao/documento
Content-Type: application/json

{
  "tipo": "CPF",
  "numero": "12345678901"
}
```

### Validar Documento (GET)
```bash
GET /api/v1/validacao/documento?tipo=CPF&numero=12345678901
```

### Status do Serviço
```bash
GET /api/v1/validacao/status
```

## 📋 Tipos de Documentos Suportados

| Tipo | Descrição | Formato | Exemplo |
|------|-----------|---------|---------|
| CPF | Cadastro de Pessoas Físicas | 11 dígitos | 12345678901 |
| CNPJ | Cadastro Nacional de Pessoa Jurídica | 14 dígitos | 12345678000199 |
| SSN | Social Security Number (EUA) | XXX-XX-XXXX | 123-45-6789 |

## 💡 Exemplos Rápidos

### cURL
```bash
curl -X POST http://localhost:8080/api/v1/validacao/documento \
  -H "Content-Type: application/json" \
  -d '{"tipo":"CPF","numero":"12345678901"}'
```

### JavaScript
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
const response = await axios.post('http://localhost:8080/api/v1/validacao/documento', {
  tipo: 'CPF',
  numero: '12345678901'
});
console.log(response.data);
```

## 🧪 Casos de Teste

Todos os clientes incluem casos de teste demonstrando:
- ✅ Validação de documentos válidos
- ❌ Validação de documentos inválidos
- ⚠️ Tipos de documentos não suportados
- 📊 Status do serviço

## 📦 Tecnologias Utilizadas

### Node.js
- axios (HTTP client)

### Python
- requests (HTTP library)

### Web
- HTML5
- CSS3
- JavaScript (Fetch API)

## 🔐 Segurança

- Serviço sem autenticação (para demonstração)
- Sem persistência de dados
- CORS configurado (Spring Boot padrão)

Para produção, adicionar:
- Autenticação/Autorização
- Rate limiting
- Monitoramento
- Logging centralizado

## 📝 Conclusão

Esses exemplos demonstram como a **Arquitetura Orientada a Serviços (SOA)** permite:
- Reutilização de funcionalidades através de diferentes linguagens
- Integração fácil com qualquer plataforma
- Contrato bem definido e documentado
- Autonomia e escalabilidade
- Redução de duplicação de código

Para mais informações sobre SOA, consulte a documentação principal do projeto.

/**
 * Cliente Node.js para Validator Service
 * 
 * Demonstra como consumir o serviço de validação de documentos
 * usando Node.js e axios.
 * 
 * Princípios SOA em ação:
 * - Interoperabilidade: Node.js acessando serviço Java
 * - Contrato bem definido: DTOs via JSON
 * - Reutilização: mesmo serviço consumido por diferentes linguagens
 */

const axios = require('axios');

// Configuração
const API_BASE_URL = 'http://localhost:8080/api/v1';
const TIMEOUT = 5000;

// Criar instância do axios com timeout
const client = axios.create({
  baseURL: API_BASE_URL,
  timeout: TIMEOUT,
  headers: {
    'Content-Type': 'application/json'
  }
});

/**
 * Validar documento usando POST
 * @param {string} tipo - Tipo de documento (CPF, CNPJ, SSN)
 * @param {string} numero - Número do documento
 */
async function validarDocumentoPost(tipo, numero) {
  try {
    console.log(`\n📝 Validando ${tipo} via POST: ${numero}`);
    
    const response = await client.post('/validacao/documento', {
      tipo,
      numero
    });

    console.log('✅ Resposta:', response.data);
    return response.data;
  } catch (error) {
    console.error('❌ Erro:', error.response?.data || error.message);
    return null;
  }
}

/**
 * Validar documento usando GET (query params)
 * @param {string} tipo - Tipo de documento
 * @param {string} numero - Número do documento
 */
async function validarDocumentoGet(tipo, numero) {
  try {
    console.log(`\n🔍 Validando ${tipo} via GET: ${numero}`);
    
    const response = await client.get('/validacao/documento', {
      params: { tipo, numero }
    });

    console.log('✅ Resposta:', response.data);
    return response.data;
  } catch (error) {
    console.error('❌ Erro:', error.response?.data || error.message);
    return null;
  }
}

/**
 * Obter status do serviço
 */
async function obterStatus() {
  try {
    console.log('\n🔔 Obtendo status do serviço...');
    
    const response = await client.get('/validacao/status');

    console.log('✅ Status:', response.data);
    return response.data;
  } catch (error) {
    console.error('❌ Erro:', error.message);
    return null;
  }
}

/**
 * Testar múltiplas validações
 */
async function testarMultiplasValidacoes() {
  const testCases = [
    { tipo: 'CPF', numero: '12345678901', esperado: true },
    { tipo: 'CPF', numero: '123', esperado: false },
    { tipo: 'CNPJ', numero: '12345678000199', esperado: true },
    { tipo: 'CNPJ', numero: '999', esperado: false },
    { tipo: 'SSN', numero: '123-45-6789', esperado: true },
    { tipo: 'SSN', numero: '123456789', esperado: false }
  ];

  console.log('\n🧪 Executando testes...\n');

  for (const testCase of testCases) {
    const result = await validarDocumentoPost(testCase.tipo, testCase.numero);
    if (result) {
      const status = result.valido === testCase.esperado ? '✅' : '❌';
      console.log(`${status} ${testCase.tipo} ${testCase.numero}: ${result.valido}`);
    }
  }
}

/**
 * Função principal
 */
async function main() {
  console.log('🚀 Cliente Node.js - Validator Service\n');
  console.log('================================\n');

  // 1. Verificar status do serviço
  const status = await obterStatus();
  if (!status) {
    console.log('\n⚠️  Serviço não está disponível em http://localhost:8080');
    console.log('⚠️  Certifique-se de que o Validator Service está rodando.');
    process.exit(1);
  }

  // 2. Testar validações individuais
  console.log('\n\n--- Testes Individuais ---');
  await validarDocumentoPost('CPF', '12345678901');
  await validarDocumentoGet('CNPJ', '12345678000199');
  await validarDocumentoPost('SSN', '123-45-6789');

  // 3. Testar casos inválidos
  console.log('\n\n--- Testes com Documentos Inválidos ---');
  await validarDocumentoPost('CPF', '123');
  await validarDocumentoPost('CPF', 'invalido');

  // 4. Testar tipo não suportado
  console.log('\n\n--- Testes com Tipo Não Suportado ---');
  await validarDocumentoPost('RG', '12345678901');

  // 5. Suite de testes
  await testarMultiplasValidacoes();

  console.log('\n\n================================');
  console.log('✨ Testes finalizados!\n');
}

// Executar
main().catch(console.error);

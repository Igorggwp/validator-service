#!/usr/bin/env python3
"""
Cliente Python para Validator Service

Demonstra como consumir o serviço de validação de documentos
usando Python e requests.

Princípios SOA em ação:
- Interoperabilidade: Python acessando serviço Java
- Contrato bem definido: DTOs via JSON
- Reutilização: mesmo serviço consumido por diferentes linguagens
"""

import requests
import json
from typing import Optional, Dict, Any
from dataclasses import dataclass

# Configuração
API_BASE_URL = "http://localhost:8080/api/v1"
TIMEOUT = 5


@dataclass
class ValidacaoResponse:
    """Resposta da validação"""
    valido: bool
    tipo: str
    mensagem: str

    @classmethod
    def from_dict(cls, data: Dict[str, Any]) -> 'ValidacaoResponse':
        return cls(
            valido=data.get('valido', False),
            tipo=data.get('tipo', ''),
            mensagem=data.get('mensagem', '')
        )

    def __str__(self) -> str:
        return f"ValidacaoResponse(valido={self.valido}, tipo={self.tipo}, mensagem={self.mensagem})"


class ValidadorClient:
    """Cliente para Validator Service"""

    def __init__(self, base_url: str = API_BASE_URL, timeout: int = TIMEOUT):
        self.base_url = base_url
        self.timeout = timeout
        self.session = requests.Session()

    def validar_documento_post(self, tipo: str, numero: str) -> Optional[ValidacaoResponse]:
        """
        Validar documento usando POST
        
        Args:
            tipo: Tipo de documento (CPF, CNPJ, SSN)
            numero: Número do documento
            
        Returns:
            ValidacaoResponse ou None em caso de erro
        """
        try:
            print(f"\n📝 Validando {tipo} via POST: {numero}")

            url = f"{self.base_url}/validacao/documento"
            payload = {"tipo": tipo, "numero": numero}

            response = self.session.post(
                url,
                json=payload,
                timeout=self.timeout
            )

            if response.status_code == 200:
                data = response.json()
                result = ValidacaoResponse.from_dict(data)
                print(f"✅ Resposta: {result}")
                return result
            else:
                print(f"❌ Erro HTTP {response.status_code}: {response.text}")
                return None

        except requests.exceptions.RequestException as e:
            print(f"❌ Erro: {str(e)}")
            return None

    def validar_documento_get(self, tipo: str, numero: str) -> Optional[ValidacaoResponse]:
        """
        Validar documento usando GET (query params)
        
        Args:
            tipo: Tipo de documento
            numero: Número do documento
            
        Returns:
            ValidacaoResponse ou None em caso de erro
        """
        try:
            print(f"\n🔍 Validando {tipo} via GET: {numero}")

            url = f"{self.base_url}/validacao/documento"
            params = {"tipo": tipo, "numero": numero}

            response = self.session.get(
                url,
                params=params,
                timeout=self.timeout
            )

            if response.status_code == 200:
                data = response.json()
                result = ValidacaoResponse.from_dict(data)
                print(f"✅ Resposta: {result}")
                return result
            else:
                print(f"❌ Erro HTTP {response.status_code}: {response.text}")
                return None

        except requests.exceptions.RequestException as e:
            print(f"❌ Erro: {str(e)}")
            return None

    def obter_status(self) -> Optional[Dict[str, Any]]:
        """
        Obter status do serviço
        
        Returns:
            Dicionário com informações de status ou None em caso de erro
        """
        try:
            print("\n🔔 Obtendo status do serviço...")

            url = f"{self.base_url}/validacao/status"
            response = self.session.get(url, timeout=self.timeout)

            if response.status_code == 200:
                data = response.json()
                print(f"✅ Status: {json.dumps(data, indent=2)}")
                return data
            else:
                print(f"❌ Erro HTTP {response.status_code}")
                return None

        except requests.exceptions.RequestException as e:
            print(f"❌ Erro: {str(e)}")
            return None

    def testar_multiplas_validacoes(self) -> None:
        """Testar múltiplas validações"""
        test_cases = [
            {"tipo": "CPF", "numero": "12345678901", "esperado": True},
            {"tipo": "CPF", "numero": "123", "esperado": False},
            {"tipo": "CNPJ", "numero": "12345678000199", "esperado": True},
            {"tipo": "CNPJ", "numero": "999", "esperado": False},
            {"tipo": "SSN", "numero": "123-45-6789", "esperado": True},
            {"tipo": "SSN", "numero": "123456789", "esperado": False},
        ]

        print("\n🧪 Executando testes...\n")

        for test_case in test_cases:
            result = self.validar_documento_post(
                test_case["tipo"],
                test_case["numero"]
            )
            if result:
                status = "✅" if result.valido == test_case["esperado"] else "❌"
                print(f"{status} {test_case['tipo']} {test_case['numero']}: {result.valido}")


def main() -> None:
    """Função principal"""
    print("🚀 Cliente Python - Validator Service\n")
    print("=" * 50 + "\n")

    client = ValidadorClient()

    # 1. Verificar status do serviço
    status = client.obter_status()
    if not status:
        print("\n⚠️  Serviço não está disponível em http://localhost:8080")
        print("⚠️  Certifique-se de que o Validator Service está rodando.")
        return

    # 2. Testar validações individuais
    print("\n\n--- Testes Individuais ---")
    client.validar_documento_post("CPF", "12345678901")
    client.validar_documento_get("CNPJ", "12345678000199")
    client.validar_documento_post("SSN", "123-45-6789")

    # 3. Testar casos inválidos
    print("\n\n--- Testes com Documentos Inválidos ---")
    client.validar_documento_post("CPF", "123")
    client.validar_documento_post("CPF", "invalido")

    # 4. Testar tipo não suportado
    print("\n\n--- Testes com Tipo Não Suportado ---")
    client.validar_documento_post("RG", "12345678901")

    # 5. Suite de testes
    client.testar_multiplas_validacoes()

    print("\n" + "=" * 50)
    print("✨ Testes finalizados!\n")


if __name__ == "__main__":
    main()

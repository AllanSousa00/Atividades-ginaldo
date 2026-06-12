# Atividade de Rede

## 1. IP da maquina

Interface: Wi-Fi

IP: 192.168.2.239

O IP e valido porque esta na faixa 192.168.x.x.

Gateway: 192.168.0.184

DNS: 192.168.0.184

## 2. Testes de conectividade

Loopback 127.0.0.1: OK

IP da propria maquina: OK

Gateway: OK

Acesso externo 8.8.8.8: OK

DNS: OK, o site www.google.com resolveu para 216.239.38.120.

## 3. Diagnostico avancado

Rota ate o 8.8.8.8:

```text
1  192.168.0.184
2  10.0.0.1
3  172.21.0.1
4  10.201.10.254
5  10.200.10.253
6  tempo esgotado
7  72.14.203.205
8  72.14.203.204
```

Conexoes ativas:

```text
192.168.2.239 -> portas remotas 443
127.0.0.1     -> conexao local ativa
```

Teste de portas:

```text
www.google.com:80  falhou
www.google.com:443 falhou
8.8.8.8:53         falhou
```

Alguns testes de porta falharam, mas tinha conexao HTTPS ativa.

## 4. Monitoramento

Wi-Fi:

```text
Recebidos: 183.880.032 bytes
Enviados: 2.526.761 bytes
Pacotes recebidos: 60.850
Pacotes enviados: 14.166
```

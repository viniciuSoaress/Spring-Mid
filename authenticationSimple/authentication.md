# Authentication Simple

### [configurações globais esta no README.md do pai.](../README.MD)

* [controller](#controller)
* [tokenService](#tokenService)


## controller


## tokenService
* Secret - valor recebido via .env/.properties.
* Issuer - variavel que não sofre alteração no valor.
* GetAlgorithm - função que retorna o algoritimo do tipo (HMAC256) para criação de hash.
* GenerateToken - função que recebe um (user) e criar o token para o mesmo.
* ValidatedToken - função que recebe um token de um determinado (user) e valida.
* GetDateInstant - função para gera o instant da função de GenerateToken.


## AuthenticationService
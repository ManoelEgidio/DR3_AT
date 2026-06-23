Music Streaming API

Projeto acadêmico em Spring Boot que oferece criação de conta, catálogo e favoritos, playlists, assinatura e autorização antifraude de transações.

Execução

Use Java 21 ou superior. Execute `mvn spring-boot:run` e acesse `http://localhost:8080`. O console H2 fica em `/h2-console`, com JDBC URL `jdbc:h2:mem:musicdb`, usuário `sa` e senha vazia. Para testar, execute `mvn test`.

Principais rotas

- `POST /api/accounts`
- `POST /api/songs` e `GET /api/songs`
- `PUT /api/accounts/{userId}/favorites/{songId}`
- `POST /api/accounts/{userId}/playlists`
- `PUT /api/accounts/{userId}/playlists/{playlistId}/songs/{songId}`
- `POST /api/accounts/{userId}/subscriptions`
- `POST /api/accounts/{userId}/transactions`

Exemplo de assinatura: `{"plan":"PREMIUM","lastFourDigits":"1234","expiration":"2028-12","cardActive":true}`.

Exemplo de transação: `{"amount":29.90,"merchant":"Music Streaming","occurredAt":"2026-06-22T15:00:00Z"}`.

As violações retornadas são `cartão-não-ativo`, `alta-frequência-pequeno-intervalo` e `transação-duplicada`.

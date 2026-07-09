# AquaRoute API

## Sobre a solução

A **AquaRoute** é uma startup de tecnologia logística que utiliza dados de **satélites orbitais**, inteligência artificial e monitoramento hidrológico em tempo real para otimizar a navegação e o transporte de cargas nos rios da Amazônia brasileira.

A Amazônia possui mais de 20.000 km de rios navegáveis — a maior malha hidroviária do mundo. Mesmo assim, praticamente não existe uma solução tecnológica moderna voltada para a logística fluvial nessa região. A AquaRoute nasce para preencher esse vazio, conectando dados espaciais a capitães, transportadoras e comunidades ribeirinhas.

### O problema

A logística fluvial amazônica é vital para milhões de pessoas, mas opera de forma quase inteiramente analógica, dependente do conhecimento empírico dos ribeirinhos e de boletins hidrológicos desatualizados. A ausência de tecnologia nessa malha gera atrasos, encalhamentos, riscos à segurança e isolamento de comunidades.

### A solução

A AquaRoute oferece uma plataforma completa de inteligência logística fluvial, combinando dados de satélite, sensores hidrológicos e IA para entregar rotas otimizadas, alertas de risco e previsões de navegabilidade em tempo real.

### Conexão com o tema da Global Solution 2026 — Space Connect

O tema da Global Solution 2026 é **Space Connect: Tecnologia Espacial Aplicada a Desafios Reais**, propondo soluções que conectem a infraestrutura espacial a problemas concretos da sociedade.

A AquaRoute responde diretamente a esse desafio. A plataforma utiliza **satélites altimétricos** para monitorar o nível dos rios da Amazônia em tempo real, **satélites LEO** para rastreamento de embarcações e cargas, e **dados climáticos orbitais** para prever a navegabilidade dos próximos 7 dias. Toda a inteligência da solução parte de dados espaciais — exatamente o que o tema Space Connect propõe: transformar a infraestrutura orbital em valor real para comunidades, setores produtivos e logística.

Além disso, a solução está alinhada aos ODS da ONU destacados pela GS 2026:

- **ODS 9** — Indústria, inovação e infraestrutura: modernização da logística fluvial amazônica com tecnologia espacial
- **ODS 11** — Cidades e comunidades sustentáveis: conectividade e previsão de abastecimento para comunidades ribeirinhas isoladas
- **ODS 13** — Ação climática: uso de dados orbitais para monitoramento hidrológico e prevenção de desastres fluviais

---

## Sobre esta API

Esta API REST foi desenvolvida com Java e Spring Boot como parte da entrega técnica da Global Solution 2026 — FIAP (disciplina: Microservice and Web Engineering & IT Services). Ela representa o backend da plataforma AquaRoute, expondo operações de gerenciamento de rotas fluviais, embarcações, trechos e alertas de risco.

---

## Funcionalidades da Plataforma

- Monitoramento do nível dos rios em tempo real via satélites altimétricos e sensores
- Previsão de navegabilidade para os próximos 7 dias com base em dados climáticos orbitais
- Roteirização inteligente que considera profundidade, correnteza, clima e distância
- Alertas automáticos de trechos com risco de encalhamento, cheias ou tempestades
- Rastreamento de embarcações e cargas em tempo real via satélite LEO
- Painel para comunidades ribeirinhas com previsão de chegada de barcos de abastecimento
- API para integração com sistemas de transportadoras, portos e defesa civil

---

## Tecnologias

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- ModelMapper
- SpringDoc OpenAPI (Swagger)
- Maven

---

## Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- [Java 17+](https://adoptium.net/)
- [Maven 3.8+](https://maven.apache.org/)
- [Docker](https://www.docker.com/)

---

## 1. Subindo o banco de dados com Docker

Execute o comando abaixo para criar e iniciar um container MySQL:

```bash
docker run -d --name mysql --rm \
-e MYSQL_ROOT_PASSWORD=root_pwd \
-e MYSQL_USER=new_user \
-e MYSQL_PASSWORD=my_pwd \
-p 3306:3306 \
mysql
```
### Dentro do DeBeaver 

Vá em Driver properties (aba no topo) e adicione a propriedade:

allowPublicKeyRetrieval = true

preencha os campos com as informações abaixo:

```bash
username=root
password=root_pwd
```

Aguarde alguns segundos até o container estar pronto. Para verificar se está rodando:

```bash
docker ps
```

Você deve ver o container `mysql-aquaroute` com status `Up`.

---

## 2. Executando a aplicação

### Opção A — via Maven (linha de comando)

Na raiz do projeto, execute:

```bash
mvn clean install
```
```bash
mvn spring-boot:run
```
Ou
```bash
./mvnw spring-boot:run
```
No Windows:

```bash
mvnw.cmd spring-boot:run
```

### Opção B — via JAR

Primeiro, gere o JAR:

```bash
./mvnw clean package -DskipTests
```

Depois execute:

```bash
java -jar target/api-aquaroute-0.0.1-SNAPSHOT.jar
```

---

## 3. Acessando a aplicação

A aplicação sobe na porta **9000**.

### Swagger UI

Acesse a documentação interativa em:

```
http://localhost:9000
```

Todos os endpoints estão documentados e podem ser testados diretamente pelo Swagger.

---

## 4. Endpoints disponíveis

Todos os endpoints seguem o padrão de versionamento `/api/v2`.

| Entidade | Base URL |
|---|---|
| Embarcações | `/api/v2/embarcacoes` |
| Rotas | `/api/v2/rotas` |
| Trechos Fluviais | `/api/v2/trechos` |
| Alertas | `/api/v2/alertas` |

### Operações disponíveis para cada entidade

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/api/v2/{entidade}` | Listar todos |
| `GET` | `/api/v2/{entidade}/{id}` | Buscar por ID |
| `POST` | `/api/v2/{entidade}` | Criar novo registro |
| `PUT` | `/api/v2/{entidade}/{id}` | Atualizar registro |
| `DELETE` | `/api/v2/{entidade}/{id}` | Excluir registro |

---

## 5. Configuração do banco de dados

As configurações de conexão estão em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/api?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root_pwd
```

O banco de dados `api` é criado automaticamente na primeira execução.

---

## 6. Encerrando o ambiente

Para parar o container MySQL:

```bash
docker stop mysql-aquaroute
```

Para remover o container:

```bash
docker rm mysql-aquaroute
```

## Imagens

<img width="973" height="687" alt="Captura de tela 2026-06-15 170752" src="https://github.com/user-attachments/assets/aa30ba05-02e0-46f9-afab-f9c81f2681ea" />

<img width="1494" height="628" alt="Captura de tela 2026-06-15 171045" src="https://github.com/user-attachments/assets/6d307087-7582-4057-90d5-4013332776fd" />

<img width="578" height="268" alt="Captura de tela 2026-06-15 170642" src="https://github.com/user-attachments/assets/a269ce8c-b47e-4db7-9998-baba84020d37" />





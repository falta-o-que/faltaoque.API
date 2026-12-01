# FaltaOquê? - API

## :open_file_folder: Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── tcc/
│   │           └── faltaoque/
│   │               ├── config/
│   │               │   ├── openapi/
│   │               │   └── security/                        
│   │               ├── controller/
│   │               ├── dto/
│   │               │   ├── request/
│   │               │   └── response/
│   │               ├── entity/
│   │               ├── enums/
│   │               ├── exception/
│   │               ├── mapper/
│   │               ├── repository/
│   │               ├── service/
│   │               └── FaltaoqueApplication.java
│   └── resources/
│       ├── db/
│       │   └── migration/
│       │       ├── mocks/
│       │       └── schema/
│       ├── static/
│       ├── templates/
│       ├── application-dev.yaml
│       └── application-prod.yaml
└── test/
    └── java/
        └── com/
            └── tcc/
                └── faltaoque/
                    └── FaltaoqueApplicationTests.java
```

## :pushpin: Endpoints da API

### Location – Listar, criar, editar e excluir localizações.
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/locations/{id}` | Buscar uma localização por id | Usuário, ADMIN |
| **PUT** | `/locations/{id}` | Atualizar uma localização | Usuário, ADMIN |
| **DELETE** | `/locations/{id}` | Deletar uma localização | Usuário, ADMIN |
| **GET** | `/locations` | Listar todas as localizações | Usuário, ADMIN |
| **POST** | `/locations` | Criar uma localização | Usuário, ADMIN |

### User – Listar, editar e excluir usuários e listar todas as despensas de um usuário.
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/users/{id}` | Buscar um usuário por id | ADMIN |
| **PUT** | `/users/{id}` | Atualizar as informações de um usuário | Usuário, ADMIN |
| **DELETE** | `/users/{id}` | Deletar um usuário | Usuário, ADMIN |
| **GET** | `/users` | Listar todos os usuários cadastrados | ADMIN |
| **GET** | `/users/{id}/pantries` | Listar todas as despensas de um único usuário | Usuário, ADMIN |
| **GET** | `/users/me` | Listar as informações do usuário autenticado  | Usuário, ADMIN |

### Purchase – Criar, editar, listar e excluir compras de uma despensa.
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/purchases/{id}` | Buscar compras por id | Usuário, ADMIN |
| **PUT** | `/purchases/{id}` | Atualizar as informações de uma compra | Usuário, ADMIN |
| **DELETE** | `/purchases/{id}` | Deletar uma compra | Usuário, ADMIN |
| **GET** | `/purchases` | Listar todas as compras | ADMIN |
| **GET** | `/purchases/{purchaseId}/products` | Listar produtos de uma compra | Usuário, ADMIN |
| **POST** | `/purchases` | Criar uma nova compra | Usuário, ADMIN |

### Category – Listar, criar, editar e excluir categorias
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/categories/{id}` | Buscar uma categoria por id | Usuário, ADMIN |
| **PUT** | `/categories/{id}` | Atualizar as informações de uma categoria | Usuário, ADMIN |
| **DELETE** | `/categories/{id}` | Deletar uma categoria | ADMIN |
| **GET** | `/categories` | Listar todas as categorias | Usuário, ADMIN |
| **POST** | `/categories` | Criar uma nova categoria | ADMIN |

### Grocery List – Listar, criar, editar e excluir listas de compras
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/grocery-lists/{id}` | Buscar uma lista de compras por id | ADMIN |
| **PUT** | `/grocery-lists/{id}` | Atualizar uma lista de compras do usuário autenticado | Usuário, ADMIN |
| **DELETE** | `/grocery-lists/{id}` | Deletar uma categoria | Usuário, ADMIN |
| **GET** | `/grocery-lists` | Listar todas as listas de compras | ADMIN |
| **POST** | `/grocery-lists` | Criar uma nova lista de compras para o usuário autenticado | Usuário, ADMIN |

### Pantry – Listar, criar, editar e excluir despensa
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/pantries/{id}` | Buscar uma despensa do usuário autenticado | Usuário, ADMIN |
| **PUT** | `/pantries/{id}` | Atualizar uma despensa do usuário autenticado | Usuário, ADMIN |
| **DELETE** | `/pantries/{id}` | Deletar uma despensa | Usuário, ADMIN |
| **GET** | `/pantries` | Listar todas as despensas | Usuário, ADMIN |
| **POST** | `/pantries` | Criar uma despensa para o usuário autenticado | Usuário, ADMIN 

### Color – Listar, criar, editar e excluir cores
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/colors/{id}` | Buscar uma cor por id | Usuário, ADMIN |
| **PUT** | `/colors/{id}` | Atualizar uma cor | ADMIN |
| **DELETE** | `/colors` | Deletar uma cor | Usuário, ADMIN |
| **GET** | `/colors` | Listar todas as cores | Público |
| **POST** | `/colors` | Adicionar uma cor | Usuário, ADMIN |

### Pantry-product – Criar, editar, listar e excluir produtos de uma compra
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/products/{id}` | Buscar produto por id | Usuário, ADMIN |
| **PUT** | `/products/{id}` | Editar produto | Usuário, ADMIN |
| **GET** | `/products` | Listar todos os produtos | Usuário, ADMIN |
| **POST** | `/poducts` | Adicionar novo produto cor | Usuário, ADMIN |
| **GET** | `/products/{purchaseId}/name` | Buscar produtos de uma compra por nome | Usuário, ADMIN |
| **GET** | `/products/{purchaseId}/category/{categoryId}` | Listar produtos de uma compra por categoria | Usuário, ADMIN |
| **DELETE** | `/products/{productId}` | Deletar um produto | Usuário, ADMIN |


#### Auth – Criar novos usuários e realizar login
| Método | Endpoint | Descrição | Autenticação
| :---: | --- | --- | :---: |
| **POST** | `/auth/sign-up` | Criar um novo usuário | Público |
| **POST** | `/auth/login` | Realizar login | Público |
| **GET** | `/auth/refresh` | Renovar o token do usuário | Público |

Pantry Invite – Criar, listar, buscar e excluir links de convites e entrar em despensas
| Método | Endpoint | Descrição | Autenticação |
| :---: | --- | --- | :---: |
| **GET** | `/pantries-invites` | Listar todos os convites | ADMIN |
| **POST** | `/pantries-invites` | Gerar o convite (válido por 12 horas) de uma despensa | Usuário, ADMIN |
| **POST** | `/pantries-invites/join/{shareInvite}` | Entrar em uma despensa pelo convite | Usuário, ADMIN |
| **GET** | `/pantries-invites/{id}` | Buscar um convite pelo id | Usuário, ADMIN |
| **DELETE** | `/pantries-invites/{id}` | Excluir um convite | Usuário, ADMIN |

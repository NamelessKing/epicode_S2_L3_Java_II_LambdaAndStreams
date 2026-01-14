# Java Streams & Lambda – Esercizio Catalogo Prodotti

## Obiettivo

L’esercizio è mirato ad acquisire dimestichezza con l’impiego delle **Java Streams** e delle **Lambda Expressions**, applicandole a un semplice modello di dominio che rappresenta un catalogo prodotti e ordini.

Dato il seguente modello, si richiede di implementare gli algoritmi indicati utilizzando esclusivamente **Stream API**.

---

## Modello di Dominio

Il sistema è composto dalle seguenti entità:

### Product
- `id : Long`
- `name : String`
- `category : String`
- `price : Double`

### Order
- `id : Long`
- `status : String`
- `orderDate : LocalDate`
- `deliveryDate : LocalDate`
- `products : List<Product>`
- `customer : Customer`

### Customer
- `id : Long`
- `name : String`
- `tier : Integer`

Relazioni:
- Un **Order** contiene una lista di **Product**
- Un **Order** è associato a un **Customer**

---

## Esercizi

### Esercizio #1
Ottenere una lista di prodotti che:
- appartengono alla categoria **"Books"**
- hanno un prezzo **maggiore di 100**

---

### Esercizio #2
Ottenere una lista di **ordini** che contengono prodotti appartenenti alla categoria **"Baby"**

---

### Esercizio #3
Ottenere una lista di prodotti che:
- appartengono alla categoria **"Boys"**
- applicare uno **sconto del 10%** al loro prezzo

---

### Esercizio #4
Ottenere una lista di prodotti:
- ordinati da clienti di livello (**tier**) pari a **2**
- con data dell’ordine compresa tra:
    - **01-Feb-2021**
    - **01-Apr-2021**

---

## Vincoli

- Tutte le operazioni devono essere implementate utilizzando **Java Streams**
- È fortemente consigliato l’uso di:
    - `filter`
    - `map`
    - `flatMap`
    - `collect`
- Evitare approcci imperativi (`for`, `while`)

---

## Obiettivo Didattico

Al termine dell’esercizio lo studente dovrebbe essere in grado di:
- Filtrare collezioni con Stream API
- Trasformare dati con `map` e `flatMap`
- Applicare logiche di business in modo dichiarativo
- Comprendere il flusso di una pipeline Stream end-to-end

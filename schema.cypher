//load products
LOAD CSV WITH HEADERS FROM "https://docs.google.com/spreadsheets/d/e/2PACX-1vSjK1tYGgMTeJueo5ftda8ZXzG4n2k22lqwmITGHzOOTTdFIys-GbW5HNEcxG3tl3U-2L2U-xZf4-kT/pub?gid=0&single=true&output=csv" AS row
MERGE
  (p:Product
    {
      id: linenumber() - 1,
      name: row.name,
      price: toFloat(row.price),
      description: row.description
    })
RETURN p;

//load customers
LOAD CSV WITH HEADERS FROM "https://docs.google.com/spreadsheets/d/e/2PACX-1vSjK1tYGgMTeJueo5ftda8ZXzG4n2k22lqwmITGHzOOTTdFIys-GbW5HNEcxG3tl3U-2L2U-xZf4-kT/pub?gid=2014733223&single=true&output=csv" AS row
MERGE (c:Customer {id: linenumber() - 1, name: row.name, address: row.address})
RETURN c;

//load purchase orders
LOAD CSV WITH HEADERS FROM "https://docs.google.com/spreadsheets/d/e/2PACX-1vSjK1tYGgMTeJueo5ftda8ZXzG4n2k22lqwmITGHzOOTTdFIys-GbW5HNEcxG3tl3U-2L2U-xZf4-kT/pub?gid=600187258&single=true&output=csv" AS row
MATCH (c:Customer {id: toInteger(row.customerId)})
MERGE
  (c)-[:PLACES]->
  (p:PurchaseOrder {id: linenumber() - 1, orderDate: row.orderDate})
RETURN p;

//load line items
LOAD CSV WITH HEADERS FROM "https://docs.google.com/spreadsheets/d/e/2PACX-1vSjK1tYGgMTeJueo5ftda8ZXzG4n2k22lqwmITGHzOOTTdFIys-GbW5HNEcxG3tl3U-2L2U-xZf4-kT/pub?gid=1232720465&single=true&output=csv" AS row
MATCH
  (o:PurchaseOrder {id: toInteger(row.orderId)}),
  (p:Product {id: toInteger(row.productId)})
MERGE
  (o)-[:HAS]->
  (l:LineItem
    {lineNumber: toInteger(row.lineNumber), quantity: toInteger(row.quantity)})-
    [:CONTAINS]->
  (p)
RETURN l;
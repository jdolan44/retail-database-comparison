//load products
LOAD CSV WITH HEADERS FROM "https://docs.google.com/spreadsheets/d/e/2PACX-1vSjK1tYGgMTeJueo5ftda8ZXzG4n2k22lqwmITGHzOOTTdFIys-GbW5HNEcxG3tl3U-2L2U-xZf4-kT/pub?gid=0&single=true&output=csv" AS row
MERGE
  (p:Product
    {
      id: toString(linenumber() - 1),
      name: row.name,
      price: toFloat(row.price),
      description: row.description
    })
RETURN p;

//load customers
LOAD CSV WITH HEADERS FROM "https://docs.google.com/spreadsheets/d/e/2PACX-1vSjK1tYGgMTeJueo5ftda8ZXzG4n2k22lqwmITGHzOOTTdFIys-GbW5HNEcxG3tl3U-2L2U-xZf4-kT/pub?gid=2014733223&single=true&output=csv" AS row
MERGE
  (c:Customer
    {id: toString(linenumber() - 1), name: row.name, address: row.address})
RETURN c;

//load purchase orders
LOAD CSV WITH HEADERS FROM "https://docs.google.com/spreadsheets/d/e/2PACX-1vSjK1tYGgMTeJueo5ftda8ZXzG4n2k22lqwmITGHzOOTTdFIys-GbW5HNEcxG3tl3U-2L2U-xZf4-kT/pub?gid=600187258&single=true&output=csv" AS row
MATCH (c:Customer {id: row.customerId})
MERGE
  (c)-[:PLACES]->
  (p:PurchaseOrder
    {id: toString(linenumber() - 1), orderDate: localdatetime(row.orderDate)})
RETURN p;

//load line items
LOAD CSV WITH HEADERS FROM "https://docs.google.com/spreadsheets/d/e/2PACX-1vSjK1tYGgMTeJueo5ftda8ZXzG4n2k22lqwmITGHzOOTTdFIys-GbW5HNEcxG3tl3U-2L2U-xZf4-kT/pub?gid=1232720465&single=true&output=csv" AS row
MATCH (o:PurchaseOrder {id: row.orderId}), (p:Product {id: row.productId})
MERGE
  (o)-
    [l:CONTAINS {
        lineNumber: toInteger(row.lineNumber),
        quantity: toInteger(row.quantity)
      }]->
  (p)
RETURN l;
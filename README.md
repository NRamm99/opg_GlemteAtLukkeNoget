# 🔒 Glemte at lukke noget… – Using `finally` to Close Resources

A simple Java exercise that demonstrates how the `finally` block is used to **always** clean up resources — even if an exception occurs.

## 🎯 Purpose
- Understand the importance of `finally`.
- Learn how to close connections safely.
- Simulate a simple database connection workflow.

## 🧪 Requirements
You must simulate a database connection using a `Connection db` variable.

Create a `try-catch-finally` flow where:

- The program **tries** to connect and do some work.
- If something goes wrong, print `"Databasefejl!"`.
- In **finally**, the connection must be closed *no matter what*.
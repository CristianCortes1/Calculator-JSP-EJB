<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style.css">
        <title>My Calculator</title>
    </head>
    <body>

        <h1>My Calculator</h1>

        <form action="CalcServlet" method="POST">

            <h2>Calculator</h2>

            <label for="num1">First number</label>
            <input type="number" id="num1" name="t1" required>

            <label for="num2">Second number</label>
            <input type="number" id="num2" name="t2">

            <label for="operation">Operation</label>
            <select name="formType" id="operation" onchange="checkOperation()">

                <option value="add">Add</option>
                <option value="subtract">Subtract</option>
                <option value="multiply">Multiply</option>
                <option value="divide">Divide</option>
                <option value="module">Module</option>
                <option value="square">Square</option>

            </select>

            <input type="submit" value="CALCULATE">

        </form>
        <script>
            function checkOperation() {

                const operation = document.getElementById("operation").value;
                const secondInput = document.getElementById("num2");
                const secondLabel = document.getElementById("labelNum2");

                if (operation === "square") {
                    secondInput.style.display = "none";
                    secondLabel.style.display = "none";
                    secondInput.required = false;
                } else {
                    secondInput.style.display = "block";
                    secondLabel.style.display = "block";
                    secondInput.required = true;
                }
            }
        </script>

    </body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Payment Form</title>
    <link rel="stylesheet" href="styles/paymentForm.css">
</head>
<body>
	<jsp:include page="navbar.jsp" />
<h2>Enter Payment Details</h2>
<form action="payInsertServlet" method="post">
    <table>
        <tr>
            <td>First Name:</td>
            <td><input type="text" name="first_name" required></td>
        </tr>
        <tr>
            <td>Last Name:</td>
            <td><input type="text" name="last_name" required></td>
        </tr>
        <tr>
            <td>Email:</td>
            <td><input type="email" name="email" required></td>
        </tr>
        <tr>
            <td>Card Number:</td>
            <td><input type="text" name="cardNum" required></td>
        </tr>
        <tr>
    <td>Expiry Date (MM/YY):</td>
    <td><input type="text" name="expiry_date" id="expiry_date" required placeholder="MM/YY" maxlength="5" onblur="validateExpiryDate()"></td>
</tr>

<script>
function validateExpiryDate() {
    const input = document.getElementById("expiry_date").value;
    const pattern = /^(0[1-9]|1[0-2])\/\d{2}$/; // MM/YY

    if (!pattern.test(input)) {
        alert("Expiry date must be in MM/YY format.");
        return false;
    }

    const today = new Date();
    const inputParts = input.split('/');
    const inputMonth = parseInt(inputParts[0], 10);
    const inputYear = parseInt('20' + inputParts[1], 10); // convert YY to YYYY

    const expiryDate = new Date(inputYear, inputMonth - 1, 1);

    // Set to last day of month
    expiryDate.setMonth(expiryDate.getMonth() + 1);
    expiryDate.setDate(0);

    if (expiryDate < today) {
        alert("Expiry date cannot be in the past.");
        document.getElementById("expiry_date").value = "";
        return false;
    }

    return true;
}
</script>

        <tr>
            <td>CVV:</td>
            <td><input type="text" name="cvv" required></td>
        </tr>
    </table>
    <br>
    <input type="checkbox" name="agree" required> I agree to the terms and conditions<br><br>
    <input type="submit" value="Pay Now">
</form>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Add Menu Item</title>

<style>

/* ---------- BACKGROUND (same as Create Restaurant) ---------- */
body {
    font-family: "Segoe UI", Arial, sans-serif;
    margin: 0;
    padding: 0;
    background: linear-gradient(135deg, #f8d8a6, #f5b979, #d2f0e8);
    min-height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
}

/* ---------- MAIN LAYOUT ---------- */
.container {
    display: flex;
    justify-content: space-between;
    align-items: center;
    width: 90%;
    max-width: 1200px;
    gap: 40px;
}

/* ---------- CHEF IMAGE RIGHT ---------- */
.chef-img {
    width: 500px;
    height: auto;
}

/* ---------- FORM CARD LEFT ---------- */
.form-card {
    background: #ffffffee;
    padding: 25px;          /* reduced from 35px */
    border-radius: 16px;
    border: 1px solid #f0f0f0;
    width: 400px;           /* reduced from 520px */
}


/* ---------- HEADING ---------- */
h2 {
    font-size: 30px;
    font-weight: 700;
    color: #3d4152;
    text-align: center;
    margin-bottom: 20px;
}

/* ---------- GRID LAYOUT (2 columns) ---------- */
.form-grid {
    display: grid;
    grid-template-columns: 1fr 1fr;
    column-gap: 25px;       /* reduced from 40px */
    row-gap: 22px;          /* reduced from 32px */
}


/* ---------- FULL WIDTH ITEMS ---------- */
.full {
    grid-column: span 2;
}

/* ---------- LABEL ---------- */
label {
    font-weight: 600;
    font-size: 15px;
    color: #3d4152;
    margin-bottom: 8px;
    display: block;
}

/* ---------- INPUTS / SELECT / TEXTAREA ---------- */
input, select, textarea {
    width: 100%;
    padding: 10px;
    border-radius: 8px;
    border: 1.6px solid #d3d3d3;
    background: #fafafa;
    font-size: 15px;
    color: #3d4152;
    transition: 0.25s;
    
}



input:focus, select:focus, textarea:focus {
    border-color: #FC8019;
    background: white;
    outline: none;
}

textarea {
    height: 60px;
    resize: none;
}

/* ---------- BUTTON ---------- */
button {
    grid-column: span 2;
    padding: 12px;
    background: #FC8019;
    border: none;
    border-radius: 10px;
    color: white;
    font-size: 16px;
    font-weight: 600;
    cursor: pointer;
    transition: 0.2s;
}



button:hover {
    background: #e46f15;
}

/* ---------- RESPONSIVE FIX ---------- */
@media (max-width: 900px) {
    .container {
        flex-direction: column;
        text-align: center;
    }
    .chef-img {
        width: 280px;
        margin-top: 20px;
    }
    .form-grid {
        grid-template-columns: 1fr;
    }
    button {
        grid-column: 1;
    }
}

</style>
</head>

<body>

<div class="container">

    <!-- LEFT SIDE: FORM -->
    <form class="form-card" action="addMenu" method="post">

        <h2>Add Menu Item</h2>

        <input type="hidden" name="restaurantId"
               value="<%= request.getParameter("restaurantId") %>">

        <div class="form-grid">

            <div class="full">
                <label>Item Name</label>
                <input type="text" name="itemName" required>
            </div>

            <div class="full">
                <label>Description</label>
                <textarea name="description" required></textarea>
            </div>

            <div>
                <label>Price</label>
                <input type="number" name="price" required>
            </div>

            <div>
                <label>Ratings</label>
                <input type="number" step="0.1" name="ratings" required>
            </div>

            <div>
                <label>Available</label>
                <select name="isAvailable" required>
                    <option value="Yes">Yes</option>
                    <option value="No">No</option>
                </select>
            </div>

            <div class="full">
                <label>Image Path</label>
                <input type="text" name="imagePath" required>
            </div>

            <button type="submit">Add Item</button>

        </div>
    </form>

    <!-- RIGHT SIDE: IMAGE -->
    <img src="imgaes/chef menu.png" class="chef-img" alt="Chef image">

</div>

</body>
</html>

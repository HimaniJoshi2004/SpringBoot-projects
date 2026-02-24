<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Used Cars Portal</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Font Awesome Icons -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(to right, #eef2f3, #d9e2ec);
        }
        .hero {
            background: #0d6efd;
            color: white;
            padding: 30px;
            border-radius: 10px;
        }
        .car-card:hover {
            transform: scale(1.03);
            transition: 0.3s;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
        }
        footer {
            background: #212529;
            color: white;
            padding: 20px 0;
        }
    </style>
</head>

<body>

<div class="container my-4">

    <!-- 🔹 HEADER -->
    <div class="hero text-center mb-4">
        <h1>
            <i class="fa-solid fa-car"></i>
            Welcome to Used Cars Hub
        </h1>
        <p class="lead">Buy trusted, inspected, and affordable used cars</p>
    </div>

    <div class="row">

        <!-- 🔐 LOGIN FORM -->
        <div class="col-md-4">
            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center">
                    <h4><i class="fa-solid fa-user-lock"></i> Customer Login</h4>
                </div>
                <div class="card-body">
                    <form action="/login" method="post">
                    
                        <div class="mb-3">
                            <label class="form-label">Username</label>
                            <input type="text" name="username" class="form-control" placeholder="Enter username" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Password</label>
                            <input type="password" name="password" class="form-control" placeholder="Enter password" required>
                        </div>

                        <button type="submit" class="btn btn-primary w-100">
                            <i class="fa-solid fa-right-to-bracket"></i> Login
                        </button>
                    </form>
                </div>
            </div>
        </div>

        <!-- 🚗 AVAILABLE USED CARS -->
        <div class="col-md-8">
            <h3 class="mb-3">
                <i class="fa-solid fa-list"></i> Available Used Cars
            </h3>

            <div class="row g-3">

                <!-- Car Card 1 -->
                <div class="col-md-6">
                    <div class="card car-card">
                        
                        <div class="card-body">
                            <h5 class="card-title">Hyundai i20</h5>
                            <p class="card-text">
                                Year: 2020<br>
                                Fuel: Petrol<br>
                                KM: 25,000
                            </p>
                            <h6 class="text-success">₹6,50,000</h6>
                            <a href="#" class="btn btn-outline-primary btn-sm">
                                <i class="fa-solid fa-eye"></i> View Details
                            </a>
                        </div>
                    </div>
                </div>

                <!-- Car Card 2 -->
                <div class="col-md-6">
                    <div class="card car-card">
                        
                        <div class="card-body">
                            <h5 class="card-title">Maruti Swift</h5>
                            <p class="card-text">
                                Year: 2019<br>
                                Fuel: Diesel<br>
                                KM: 40,000
                            </p>
                            <h6 class="text-success">₹5,20,000</h6>
                            <a href="#" class="btn btn-outline-primary btn-sm">
                                <i class="fa-solid fa-eye"></i> View Details
                            </a>
                        </div>
                    </div>
                </div>

                <!-- You can load cars dynamically using th:each -->
            </div>
        </div>
    </div>
</div>

<!-- 🏢 FOOTER -->
<footer class="text-center mt-4">
    <div class="container">
        <p class="mb-1">
            <i class="fa-solid fa-building"></i> Used Cars Hub Pvt. Ltd.
        </p>
        <p class="mb-1">
            <i class="fa-solid fa-location-dot"></i> Pune, Maharashtra, India
        </p>
        <p class="mb-0">
            
            <i class="fa-solid fa-envelope"></i> support@usedcarshub.com
        </p>
    </div>
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>

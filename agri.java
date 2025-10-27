
[8:48 AM, 10/17/2025] ROHIDH: <!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>🌾 AgriPulse – Smart Farming Tools</title>
  <style>
    body {
      margin: 0;
      font-family: 'Segoe UI', sans-serif;
      background: linear-gradient(135deg, #fdfcfb, #e2d1c3);
      text-align: center;
      padding: 80px;
    }
    h1 {
      font-size: 40px;
      color: #2d6a4f;
    }
    .nav-btn {
      display: block;
      margin: 20px auto;
      padding: 15px 25px;
      font-size: 20px;
      border-radius: 12px;
      background: linear-gradient(90deg, #2d6a4f, #52b788);
      color: white;
      text-decoration: none;
      width: 250px;
      font-weight: bold;
      transition: 0.3s;
    }
    .nav-btn:hover {
      background: linear-gradient(90deg, #52b788, #2d6a4f);
    }
  </style>
</head>
<body>
  <h1>🚜 AgriPulse – Smart Farming Assistant 🌱</h1>
  <a href="calendar.html" class="nav-btn">🗓️ Farm Calendar</a>
  <a href="geo.html" class="nav-btn">📍 Geo-Farming</a>
  <a href="quiz.html" class="nav-btn">🧠 Farmer Quiz</a>
</body>
</html>
[8:48 AM, 10/17/2025] ROHIDH: calendar.html  <!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>🗓️ Farm Calendar – AgriPulse</title>
  <style>
    body { font-family: 'Segoe UI', sans-serif; padding: 20px; background: #f0fff4; }
    .card { background: white; padding: 20px; border-radius: 15px; box-shadow: 0 6px 12px rgba(0,0,0,0.2); }
    input, button { padding: 10px; margin: 5px; border-radius: 8px; }
    button { background: linear-gradient(90deg, #2d6a4f, #52b788); color: white; border: none; cursor: pointer; }
    ul li { background: #d8f3dc; margin: 5px; padding: 8px; border-radius: 8px; }
    a { display: inline-block; margin-top: 15px; text-decoration: none; color: #2d6a4f; font-weight: bold; }
  </style>
</head>
<body>
  <div class="card">
    <h2>🗓️ Farm Calendar</h2>
    <p>Set reminders for sowing & harvesting</p>
    <input type="text" id="crop" placeholder="🌱 Enter crop name">
    <input type="date" id="sowingDate">
    <button onclick="addReminder()">➕ Add Reminder</button>
    <ul id="reminderList"></ul>
    <a href="index.html">⬅️ Back to Home</a>
  </div>

  <script>
    function addReminder() {
      let crop = document.getElementById("crop").value;
      let sowingDate = document.getElementById("sowingDate").value;
      if (!crop || !sowingDate) {
        alert("Please enter crop and sowing date!");
        return;
      }
      let sowDate = new Date(sowingDate);
      let harvestDate = new Date(sowingDate);
      harvestDate.setMonth(harvestDate.getMonth() + 4);
      let reminder = ${crop} → 🌱 Sow: ${sowDate.toDateString()} | 🌾 Harvest: ${harvestDate.toDateString()};
      let li = document.createElement("li");
      li.textContent = reminder;
      document.getElementById("reminderList").appendChild(li);
      document.getElementById("crop").value = "";
      document.getElementById("sowingDate").value = "";
    }
  </script>
</body>
</html>


geo.html  
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>📍 Geo-Farming – AgriPulse</title>
  <style>
    body { font-family: 'Segoe UI', sans-serif; padding: 20px; background: #f0f8ff; }
    .card { background: white; padding: 20px; border-radius: 15px; box-shadow: 0 6px 12px rgba(0,0,0,0.2); text-align: center; }
    button { padding: 12px; border-radius: 8px; background: linear-gradient(90deg, #2d6a4f, #52b788); color: white; font-size: 16px; border: none; cursor: pointer; }
    button:hover { background: linear-gradient(90deg, #52b788, #2d6a4f); }
    a { display: inline-block; margin-top: 15px; text-decoration: none; color: #2d6a4f; font-weight: bold; }
  </style>
</head>
<body>
  <div class="card">
    <h2>📍 Geo-Farming</h2>
    <p>Get suggestions based on your location</p>
    <button onclick="getGeoFarming()">📡 Get Suggestions</button>
    <p id="geoResult"></p>
    <a href="index.html">⬅️ Back to Home</a>
  </div>

  <script>
    function getGeoFarming() {
      if (navigator.geolocation) {
        navigator.geolocation.getCurrentPosition(function(pos) {
          let lat = pos.coords.latitude;
          let lon = pos.coords.longitude;
          document.getElementById("geoResult").innerHTML =
            `📍 Location: (${lat.toFixed(2)}, ${lon.toFixed(2)})<br>
             🌱 Suggested Crop: 🌽 Maize<br>
             💧 Rainfall: Medium<br>
             🌍 Soil: Alluvial<br>
             🐝 Tip: Encourage pollinators for better yield`;
        });
      } else {
        document.getElementById("geoResult").innerHTML = "❌ Location not supported";
      }
    }
  </script>
</body>
</html>

quiz.html  <!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>🧠 Farmer Quiz – AgriPulse</title>
  <style>
    body { font-family: 'Segoe UI', sans-serif; padding: 20px; background: #fff7e6; text-align: center; }
    .card { background: white; padding: 20px; bor…
[8:48 AM, 10/17/2025] ROHIDH: <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Agri Pulse Dashboard</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body class="bg-green-50 font-poppins">
<header class="text-center py-8 bg-green-700 text-white shadow-lg">
    <h1 class="text-3xl font-bold flex items-center justify-center gap-2">
        <span class="animate-bounce">🌱</span> Agri Pulse Dashboard
    </h1>
    <p class="mt-2 text-sm">Your Smart Farming Assistant</p>
</header>

<main class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-…
[8:48 AM, 10/17/2025] MITRA: <!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>🌾 Farmer Weather & Crop Suggestion</title>
</head>
<body>
  <h1>🌾 Farmer Weather & Crop Guide</h1>
  <select id="lang">
    <option value="en">English</option>
    <option value="ta">தமிழ்</option>
  </select>
  <p>Detecting your location... ⏳</p>
  <div id="result"></div>

  <script>
    navigator.geolocation.getCurrentPosition(success, error);

    function success(position) {
      const lat = position.coords.latitude;
      const lon = position.coords.longitude;
      const lang = document.getElementById("lang").value;

      fetch(weather?lat=${lat}&lon=${lon}&lang=${lang})
        .then(res => res.text())
        .then(data => document.getElementById("result").innerHTML = data)…
[8:48 AM, 10/17/2025] ROHIDH: <!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>🌾 Crop Calendar Entry</title>
  <script src="https://cdn.tailwindcss.com"></script>
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">
</head>
<body class="bg-green-50 font-poppins min-h-screen flex items-center justify-center">

  <div class="bg-white shadow-2xl rounded-2xl p-10 max-w-md w-full">
    <h1 class="text-2xl font-bold text-green-700 mb-6 text-center flex items-center justify-center gap-2">
      <span class="animate-bounce">🌱</span> Crop Cultivation Entry
    </h1>

    <form action="CropServlet" method="get" class="space-y-5">

      <!-- Crop Selector -->
      <div>
        <label for="crop" class="block text-gr…

document.getElementById("formLogin").addEventListener("submit", function(e){
    const correo = document.getElementById("correo").value.trim();
    const password = document.getElementById("password").value.trim();

    const msg = document.getElementById("msg");


    msg.innerText = "";

    if(correo === "" || password === ""){
        msg.innerText = "Falta correo o contraseña";
        e.preventDefault();
    }

});

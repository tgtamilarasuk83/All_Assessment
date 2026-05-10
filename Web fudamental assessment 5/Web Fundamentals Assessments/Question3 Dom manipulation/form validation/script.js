document.getElementById("form").onsubmit = function(e) {

    let valid = true;

    
    let name = document.getElementById("name").value;
    if (name == "") {
        document.getElementById("nameError").innerText = "Enter your name";
        valid = false;
    } else {
        document.getElementById("nameError").innerText = "";
    }

  

 

    if (!valid) {
        e.preventDefault();
    }
};

function initSocket(contents, container, ajouterContenu) {
    
    // Création d'un nouvel objet WebSocket qui se connecte au serveur Spring Boot
    // L'URL doit correspondre à ton endpoint configuré côté serveur (/ws/event)
    const socket = new WebSocket("ws://localhost:8081/ws/event");

    // Callback déclenché quand la connexion est établie avec succès
    socket.onopen = () => {
        console.log("✅ Connexion ouverte"); // Log dans la console
        socket.send("echo: Le client publisher-web vous écoute avec succès ."); // Envoie un message au serveur (⚠️ la variable 'echo' doit être définie avant)
    };

    // Callback déclenché quand un message est reçu du serveur
    socket.onmessage = (event) => {
        console.log(event.data);
        const data=JSON.parse(event.data);
        switch(data.type){
            case "/event/new":
                ajouterContenu(data.payload, container);
                break;
            case "/event/update":
                
                break;
            case "/event/delete" :
                deleting(data.payload, contents, container);
                break;
            case "/vue/new":
                addingVue(data.payload, contents, container);
                break;
            case "/commentaire/new":
                    addingComment(data.payload, contents, container);
                break;
        }
        console.log(event);
    };

    // Callback déclenché en cas d'erreur de connexion ou de communication
    socket.onerror = (error) => {
        console.error("❌ Erreur WebSocket :", error);
    };

    // Callback déclenché quand la connexion est fermée (par le client ou le serveur)
    socket.onclose = () => {
        console.log("🔌 Connexion fermée");
    };  
}
function deleting(idEvent, contents, container){
    let i=0;
   let index=contents.indexOf(parseInt(idEvent));
   let enfant=container.children[index];
   container.removeChild(container.children[index]);
   contents.splice(index, 1);
}
function addingComment(data, contents, container){
    let index=contents.indexOf(parseInt(data.idEvent));
    let enfant=container.children[index];
    let v=enfant.querySelector(".comment-count");
    let count=parseInt(v.textContent);
     if (v){
         v.textContent=data.count;
     }  
       const modal = document.getElementById("eventModal");
       if (modal.classList.contains("show")) {
          let c=document.getElementById("count-modal-commentaires");
          let modalCommentaires=document.getElementById("modalCommentaires");
            	modalCommentaires.innerHTML+=`
	 <li class="comment-item">
	   <div class="comment-bubble">
		 <div class="comment-header">
		   <span class="date">${formaterDate(new Date(data.commentaire.commenteLe))}</span>
		 </div>
		 <p class="comment-content">${data.commentaire.commentaire}</p>
	   </div>
	 </li>
   `; 
        c.textContent=data.count;
          
       }  
    eventsList[index].commentaires.push(data.commentaire);
}
function addingVue(vue, contents, container){
     let i=0;
     let index=contents.indexOf(parseInt(vue.idEvent));
     let enfant=container.children[index];
     let v=enfant.querySelector(".vue-count");
     if (v){
         v.textContent=vue.count;
     }
     const modal = document.getElementById("eventModal");
       if (modal.classList.contains("show")) {
          let c=document.getElementById("count-modal-vues");
          c.textContent=vue.count;
       }
}
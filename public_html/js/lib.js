function ajouterContenu(evt, container){
    const card = document.createElement("div");
    card.className = "card";
    const img = document.createElement("img");
    const image = evt.image;
    let src=convertirImageEnBase64(image);
    img.src=src;
    card.innerHTML = `
      <img src="${img.src}" alt="${evt.titre}" loading="lazy">
      <div class="card-content">
        <h3>${evt.titre}</h3>
        <p><strong>📅 Date :</strong> ${formaterDate(new Date(evt.publieLe))}</p>
        <p><strong>📁 Catégorie :</strong> ${evt.categorie}</p>
        <p>${evt.contenu}</p>
      <hr/>       
        <p class="meta">👁️ <span class="vue-count">${evt.vues!==null?evt.vues.length:0}</span> vues • 💬 <span class="comment-count">${evt.commentaires!==null?evt.commentaires.length:0} </span>commentaires</p>        
      </div>
    `;
    card.addEventListener("click", ()=>{
          // 🔁 Enregistrement de la vue
          const params={event:{idEvent:evt.idEvent}};
         fetch("http://localhost:8080/apis/vues", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body:JSON.stringify(params)
          })
          .then(res => res.json())
          .then(count => {
              console.log("Le content vue ", count);
            // 🔄 Mise à jour du compteur dans la carte
            const vueCount = card.querySelector(".vue-count");
            vueCount.textContent = count;
             document.getElementById("count-modal-vues").textContent=count;
          })
          .catch(err => console.error("Erreur lors de l'enregistrement de la vue :", err));           
          // 🪟 Ouverture du modal
          document.getElementById("modalImage").src = img.src;
          document.getElementById("modalTitre").textContent = evt.titre;
          document.getElementById("modalDate").textContent = formaterDate(new Date(evt.publieLe));
          document.getElementById("modalCategorie").textContent = evt.categorie;
          document.getElementById("modalContenu").textContent = evt.contenu;
          document.getElementById("count-modal-commentaires").textContent=evt.commentaires.length;

const modalCommentaires=document.getElementById("modalCommentaires");
modalCommentaires.innerHTML="";
evt.commentaires.forEach(c=>{
	modalCommentaires.innerHTML+=`
	 <li class="comment-item">
	   <div class="comment-bubble">
		 <div class="comment-header">
		   <span class="date">${formaterDate(new Date(c.commenteLe))}</span>
		 </div>
		 <p class="comment-content">${c.commentaire}</p>
	   </div>
	 </li>
   `;               
}); 
        
          const modal = new bootstrap.Modal(document.getElementById("eventModal"));
          modal.show();        
    });    
    container.appendChild(card);
    contents.push(evt.idEvent);
}     
function convertirImageEnBase64(image){
    let source;
    if (typeof image === "string") {
      source = "data:image/jpeg;base64," + image;
    } 
    else if (Array.isArray(image)) {
      const uint8Array = new Uint8Array(image.map(v => v & 0xff));
      let binary = "";
      for (let i = 0; i < uint8Array.length; i++) {
        binary += String.fromCharCode(uint8Array[i]);
      }
      source = "data:image/jpeg;base64," + btoa(binary);
    }  
    return source;
}
function formaterDate(datelong){
    const timestamp = datelong; // exemple en millisecondes
    const date = new Date(timestamp);

    const datePart = date.toLocaleDateString('fr-FR', {
      day: '2-digit',
      month: '2-digit',
      year: 'numeric'
    });

    const timePart = date.toLocaleTimeString('fr-FR', {
      hour: '2-digit',
      minute: '2-digit',
      second: '2-digit'
    });

    const formatted = `${datePart} ${timePart}`;
    console.log(formatted); // Résultat : "24/10/2023 14:00:00"

        return formatted;
 }
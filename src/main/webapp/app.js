document.addEventListener("DOMContentLoaded", function () {

  // 1️⃣ Afficher le mois courant (UI uniquement)
  const monthLabel = document.getElementById("month");
  if (monthLabel) {
    const months = [
      "Janvier","Février","Mars","Avril","Mai","Juin",
      "Juillet","Août","Septembre","Octobre","Novembre","Décembre"
    ];
    const now = new Date();
    monthLabel.textContent = months[now.getMonth()] + " " + now.getFullYear();
  }

  // 2️⃣ Validation simple du formulaire (UX)
  const form = document.querySelector("form");
  if (form) {
    form.addEventListener("submit", function (e) {
      const montant = form.querySelector("input[name='montant']").value;

      if (montant <= 0) {
        alert("Le montant doit être supérieur à 0");
        e.preventDefault(); // bloque l’envoi
      }
    });
  }

  // 3️⃣ Confirmation avant suppression
  document.querySelectorAll(".btn-supprimer").forEach(btn => {
    btn.addEventListener("click", function (e) {
      if (!confirm("Supprimer cette dépense ?")) {
        e.preventDefault();
      }
    });
  });

});

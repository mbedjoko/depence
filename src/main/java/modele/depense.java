	package modele;
	
	public class depense {
	
	    private int id;
	    private String date;
	    private String description;
	    private double montant;
	    private String categorie;
	
	    public depense(int id, String date, String description, double montant, String categorie) {
	        this.id = id;
	        this.date = date;
	        this.description = description;
	        this.montant = montant;
	        this.categorie = categorie;
	    }
	
	    public int getId() { return id; }
	    public String getDate() { return date; }
	    public String getDescription() { return description; }
	    public double getMontant() { return montant; }
	    public String getCategorie() { return categorie; }
	}

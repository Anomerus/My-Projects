public class Cerere {
    private int id;
    private String nume;
    private String prenume;
    private String adresa;
    private String tipPensie;
    private int varsta;
    private int stagiu;
    private String sex;
    private Integer gradInvaliditate;
    private Integer nrUrmasi;
    private Double cupon;
    private String numarInregistrare;
    private String status;
    private Double valoarePensie;
    private String dataPlata;
    private String numarDecizie;

    public Cerere(int id, String nume, String prenume, String adresa, String tipPensie,
                  int varsta, int stagiu, String sex, Integer gradInvaliditate, Integer nrUrmasi,
                  Double cupon, String numarInregistrare, String status,
                  Double valoarePensie, String dataPlata, String numarDecizie) {
        this.id = id;
        this.nume = nume;
        this.prenume = prenume;
        this.adresa = adresa;
        this.tipPensie = tipPensie;
        this.varsta = varsta;
        this.stagiu = stagiu;
        this.sex = sex;
        this.gradInvaliditate = gradInvaliditate;
        this.nrUrmasi = nrUrmasi;
        this.cupon = cupon;
        this.numarInregistrare = numarInregistrare;
        this.status = status;
        this.valoarePensie = valoarePensie;
        this.dataPlata = dataPlata;
        this.numarDecizie = numarDecizie;
    }

    public int getId() { return id; }
    public String getNume() { return nume; }
    public String getPrenume() { return prenume; }
    public String getAdresa() { return adresa; }
    public String getTipPensie() { return tipPensie; }
    public int getVarsta() { return varsta; }
    public int getStagiu() { return stagiu; }
    public String getSex() { return sex; }
    public Integer getGradInvaliditate() { return gradInvaliditate; }
    public Integer getNrUrmasi() { return nrUrmasi; }
    public Double getCupon() { return cupon; }
    public String getNumarInregistrare() { return numarInregistrare; }
    public String getStatus() { return status; }
    public Double getValoarePensie() { return valoarePensie; }
    public String getDataPlata() { return dataPlata; }
    public String getNumarDecizie() { return numarDecizie; }

    public void setNumarDecizie(String numarDecizie) {
        this.numarDecizie = numarDecizie;
    }
}

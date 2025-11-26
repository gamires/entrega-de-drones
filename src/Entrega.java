import java.time.LocalDateTime;

public class Entrega {
    private int id;
    private int idProduto;
    private int idCliente;
    private Drone drone;
    private int peso;
    private String status;
    private LocalDateTime dataCompra;

    public Entrega(int idProduto, int idCliente, Drone drone, int peso) {
        this.idProduto = idProduto;
        this.idCliente = idCliente;
        this.drone = drone;
        this.peso = peso;
        this.status = "Pendente";
        this.dataCompra = LocalDateTime.now();
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }
    
    public int getIdProduto() { return idProduto; }
    
    public int getIdCliente() { return idCliente; }
    
    public Drone getDrone() { return drone; }
    
    public int getPeso() { return peso; }
    
    public String getStatus() { return status; }
    
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getDataCompra() { return dataCompra; }
}
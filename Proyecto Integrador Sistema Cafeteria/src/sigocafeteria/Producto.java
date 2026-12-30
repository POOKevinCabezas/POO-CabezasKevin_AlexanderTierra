package sigocafeteria;

public class Producto 
{
    public static final double IVA = 0.15;
    private static final int STOCK_MINIMO_DEFECTO = 5;
    private static int totalProductosRegistrados = 0;

    private final String codigoUnico;
    private String nombre = "Sin nombre";
    private String categoria = "Sin categoría";
    private double precio = 0.01;
    private int stock = 0;
    private int stockMinimo = STOCK_MINIMO_DEFECTO;
    private boolean disponible = true;

    public Producto(String codigoUnico, String nombre, String categoria, double precio, int stock, int stockMinimo) 
    {
        
    	boolean valido = true;
        if (codigoUnico != null && !codigoUnico.trim().equals("")) 
	{
            this.codigoUnico = codigoUnico.trim();
        } 
	else 
	{
            this.codigoUnico = "SIN-CODIGO";
            System.out.println("Falla obtenida: El código único no puede estar vacío.");
            valido = false;
        }
        valido = setNombre(nombre) && valido;
        valido = setCategoria(categoria) && valido;
        valido = setPrecio(precio) && valido;
        valido = setStock(stock) && valido;
        valido = setStockMinimo(stockMinimo) && valido;
        this.disponible = true;
        if (valido) 
	{
            totalProductosRegistrados++;   
        }
    }

    public Producto(String codigoUnico, String nombre, String categoria, double precio) 
    {
        this(codigoUnico, nombre, categoria, precio, 0, STOCK_MINIMO_DEFECTO);
    }

    // Getters
    public String getCodigoUnico() 
    { 
	return codigoUnico; 
    }
    public String getNombre() 
    { 
	return nombre; 
    }
    public String getCategoria() 
    { 
	return categoria; 
    }
    public double getPrecio() 
    { 
	return precio; 
    }
    public int getStock() 
    { 
	return stock; 
    }
    public int getStockMinimo() 
    { 
	return stockMinimo; 
    }
    public boolean isDisponible() 
    { 
	return disponible; 
    }
    public static int getTotalProductosRegistrados() 
    { 
	return totalProductosRegistrados; 
    }

   
    public boolean setNombre(String nombre) 
    {
        if (nombre != null && !nombre.trim().equals("")) 
	{
            this.nombre = nombre.trim();
            return true;
        }
        System.out.println("Falla obtenida: El nombre no puede estar vacío.");
        return false;
    }

    public boolean setCategoria(String categoria) 
    {
        if (categoria != null && !categoria.trim().equals("")) 
	{
            this.categoria = categoria.trim();
            return true;
        }
        System.out.println("Falla obtenida: La categoría no puede estar vacía.");
        return false;
    }

    public boolean setPrecio(double precio) 
    {
        if (precio > 0) 
	{
            this.precio = precio;
            return true;
        }
        System.out.println("Falla obtenida: El precio de '" + nombre + "' debe ser mayor a 0.");
        return false;
    }

    public boolean setStock(int stock) 
    {
        if (stock >= 0) 
	{
            this.stock = stock;
            return true;
        }
        System.out.println("Falla obtenida: El stock no puede ser negativo.");
        return false;
    }

    public boolean setStockMinimo(int stockMinimo) 
    {
        if (stockMinimo >= 0) 
	{
            this.stockMinimo = stockMinimo;
            return true;
        }
        System.out.println("Falla obtenida: El stock mínimo no puede ser negativo.");
        return false;
    }

    public void setDisponible(boolean disponible)  
    {
        this.disponible = disponible;
    }


    public boolean vender(int cantidad) 
    {
        if (!disponible) 
	{
            System.out.println("Falla obtenida: El producto '" + nombre + "' no está disponible.");
            return false;
        }
        if (cantidad > 0 && cantidad <= stock) 
	{
            stock -= cantidad;
            if (isStockBajo()) 
	    {
                System.out.println("Alerta: '" + nombre + "' quedó en stock crítico (" + stock + " unidades).");
            }
            return true;
        }
        System.out.println("Falla obtenida: Stock insuficiente o cantidad inválida para vender: " + nombre);
        return false;
    }

    public boolean reponer(int cantidad) 
    {
        if (cantidad > 0) 
	{
            stock += cantidad;
            return true;
        }
        System.out.println("Falla obtenida: La cantidad a reponer debe ser mayor a 0.");
        return false;
    }

    public boolean isStockBajo() 
    {
        return stock <= stockMinimo;
    }

    public double calcularSubtotal(int cantidad) 
    {
        if (cantidad > 0) 
	{
            return precio * cantidad;
        }
        System.out.println("Falla obtenida: La cantidad debe ser mayor a 0.");
        return 0;
    }

    public double calcularPrecioConIva() 
    {
        return precio * (1 + IVA);
    }

    @Override
    public String toString() 
    {
        String estadoTexto = disponible ? "Activo" : "Inactivo";
        return "[" + categoria + "] " + nombre + " (ID: " + codigoUnico + ") - Precio: $"
                + String.format("%.2f", precio) + " | Stock: " + stock + " [" + estadoTexto + "]";
    }
}
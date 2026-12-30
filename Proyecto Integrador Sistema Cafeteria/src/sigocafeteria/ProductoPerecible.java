package sigocafeteria;

public class ProductoPerecible extends Producto
{
	public static final int dias_por_vencer_limite = 2;
	public static final double descuento_por_vencer = 0.25;
	private int diasParavencer;

	public ProductoPerecible(String codigoUnico, String nombre, String categoria, double precio, int stock, int stockMinimo, int 	diasParavencer) 
	{
		super(codigoUnico, nombre, categoria, precio, stock, stockMinimo);
		if (!setdiasParavencer(diasParavencer)) 
		{
			this.diasParavencer = 0;
		}
	}


	public ProductoPerecible(String codigoUnico, String nombre, String categoria, double precio, int diasParavencer) 
	{
	
		this(codigoUnico, nombre, categoria, precio, 0, 5, diasParavencer);
	}


	public int getdiasParavencer() 	
	{
		return diasParavencer;
	}

	public boolean setdiasParavencer(int diasParavencer) 
	{
	
		if(diasParavencer >= 0) 
		{
			this.diasParavencer = diasParavencer;
			return true;
		}

		System.out.println("Falla obtenida: Los días para vencer no pueden ser negativos.");
		return false;

	}

	public boolean Porvencer() 
	{
		return diasParavencer <= dias_por_vencer_limite;
	}


	public double calcularSubtotalConPromocion(int cantidad) 
	{	
		double subtotal = calcularSubtotal(cantidad);
		if(subtotal > 0 && Porvencer()) 
		{
			double rebaja = subtotal * descuento_por_vencer;
			return Math.round((subtotal - rebaja) * 100.0) / 100.0;
		}

		return Math.round(subtotal * 100.0) / 100.0;
	}

	public void RetirarporVencimiento() 
	{	
		if(getStock() > 0) 
		{
			System.out.println("Aviso: Retirado por vencimiento: " + getNombre());
			vender(getStock());
		}
	}
}

package Santuario;

public abstract class Planta implements SerVivo{
	boolean tieneClorofila;
	
	public void hacerFotosintesis()
	{
		return;
	}
	
	public abstract void esparcirSemillas();

	public boolean isTieneClorofila() {
		return tieneClorofila;
	}

	public void setTieneClorofila(boolean tieneClorofila) {
		this.tieneClorofila = tieneClorofila;
	}

}

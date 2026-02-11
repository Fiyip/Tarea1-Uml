package Santuario;

public abstract class Animal implements SerVivo{
	String edad;
	
	public void hacerSonido()
	{
		return;
	}

	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

}

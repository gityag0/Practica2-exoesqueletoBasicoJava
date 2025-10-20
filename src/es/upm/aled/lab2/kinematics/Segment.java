package es.upm.aled.lab2.kinematics;

import java.util.ArrayList;
import java.util.List;

 /**
 * Clase que representa un segmento en la interfaz gráfica (GUI) que dibuja los huesos del exoesqueleto en pantalla.
 * Cada segmento se identifica por su longitud y su ángulo.
 * Además, cada segmento contiene una lista de sus hijos, es decir, los segmentos a los que está conectado.
 *
 * 
 * @author Yago Gil
 */

public class Segment {
	
	private double length;
	private double angle;
	private List <Segment> children;
	/**
	 * Construye un segmento.
	 * 
	 * @param length La longitud del segmento que creamos.
	 * @param angle El angulo que forma el segmento.
	 */
	
	public Segment(double length, double angle) {
		super();
		this.length = length;
		this.angle = angle;
		this.children= new ArrayList<Segment>();
	
	}
	
	/**
	 * Duevuelve el angulo.
	 * 
	 * @return El angulo del segmento.
	 */

	public double getAngle() {
		return angle;
	}

	/**
	 * Guarda el angle que pongamos en la variable angle
	 * 
	 * @param angle El angulo del segmento con respecto al anterior
	 */
	public void setAngle(double angle) {
		this.angle = angle;
	}

	/**
	 * Devuelve la longitud del segmento
	 * @return length Longitud del segmento
	 */
	public double getLength() {
		return length;
	}

	/**
	 * Devuelve la lista de segmentos hijos
	 * @return children La lista con los segmentos hijos
	 */
	public List<Segment> getChildren() {
		return children;
	}
	
	/**
	 * Añade un segmento a la lista de segmentos hijos del segmento creado, ademas regula que no se repinta ningún hijo.
	 * @param hijo Segmento hijo del segmento creado
	 */
	public void addChild(Segment hijo) {	
		if(!children.contains(hijo))
			children.add(hijo);
	}
	
	
	
	
	
	

}

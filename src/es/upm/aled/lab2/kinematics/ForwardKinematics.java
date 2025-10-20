package es.upm.aled.lab2.kinematics;

import es.upm.aled.lab2.gui.Node;

/**
 * This class implements a forward kinematics algorithm using recursion. It
 * expects a tree of Segments (defined by its length and angle with respect to
 * the previous Segment in the tree) and returns a tree of Nodes (defined by
 * their absolute coordinates in a 2-dimensional space).
 * 
 * @author rgarciacarmona
 */
public class ForwardKinematics {

	/**
	 * Returns a tree of Nodes to be used by SkeletonPanel to draw the position of
	 * an exoskeleton. This method is the public facade to a recursive method that
	 * builds the result from a tree of Segments defined by their angle and length,
	 * and the relationship between them (which Segment is children of which).
	 * 
	 * @param root    The root of the tree of Segments.
	 * @param originX The X coordinate for the origin point of the tree.
	 * @param originY The Y coordinate for the origin point of the tree.
	 * @return The tree of Nodes that represent the exoskeleton position in absolute
	 *         coordinates.
	 */
	// Public method: returns the root of the position tree
	public static Node computePositions(Segment root, double originX, double originY) { //Fachada	
		return computePositions(root,originX,originY,0); //Pues al principio no hay ángulo acumulado
	}

	
	// Private helper method that implements the recursive algorithm
	private static Node computePositions(Segment link, double baseX, double baseY, double accumulatedAngle) {
		accumulatedAngle += link.getAngle();
		
		long startTime= System.nanoTime();//Para medir los tiempos
		
		//Ahora aplico las formulas del guion
		double xi= baseX+link.getLength()*Math.cos(accumulatedAngle);
		double yi= baseY+link.getLength()*Math.sin(accumulatedAngle);
		
		//Ahora creo el nodo con las nuevas coordenadas proporcionadas
		Node node= new Node (xi,yi);
		
		if(link.getChildren().size()==0){//Caso base
			long runningTime = System.nanoTime() - startTime;
			System.out.println("Tiempo de computePositions para un segmento con "
			+ link.getChildren().size() + " hijos: "
			+ runningTime + " nanosegundos");
			return node;
		}
		for(Segment hijo : link.getChildren()) 
			node.addChild(computePositions(hijo,xi,yi,accumulatedAngle));
		
		long runningTime = System.nanoTime() - startTime;
		System.out.println("Tiempo de computePositions para un segmento con "
		+ link.getChildren().size() + " hijos: "
		+ runningTime + " nanosegundos");
		return node;	
				
	}
}
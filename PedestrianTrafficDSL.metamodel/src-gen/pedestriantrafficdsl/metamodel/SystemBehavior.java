/**
 */
package pedestriantrafficdsl.metamodel;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>System Behavior</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.SystemBehavior#getStates <em>States</em>}</li>
 * </ul>
 *
 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getSystemBehavior()
 * @model
 * @generated
 */
public interface SystemBehavior extends EObject {
	/**
	 * Returns the value of the '<em><b>States</b></em>' containment reference list.
	 * The list contents are of type {@link pedestriantrafficdsl.metamodel.TrafficState}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>States</em>' containment reference list.
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getSystemBehavior_States()
	 * @model containment="true"
	 * @generated
	 */
	EList<TrafficState> getStates();

} // SystemBehavior

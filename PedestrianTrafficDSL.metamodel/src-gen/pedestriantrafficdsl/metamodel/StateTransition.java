/**
 */
package pedestriantrafficdsl.metamodel;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>State Transition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.StateTransition#getTarget <em>Target</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.StateTransition#getTrigger <em>Trigger</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.StateTransition#isOnButtonPress <em>On Button Press</em>}</li>
 * </ul>
 *
 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getStateTransition()
 * @model
 * @generated
 */
public interface StateTransition extends EObject {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(TrafficState)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getStateTransition_Target()
	 * @model
	 * @generated
	 */
	TrafficState getTarget();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.StateTransition#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(TrafficState value);

	/**
	 * Returns the value of the '<em><b>Trigger</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Trigger</em>' reference.
	 * @see #setTrigger(Component)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getStateTransition_Trigger()
	 * @model
	 * @generated
	 */
	Component getTrigger();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.StateTransition#getTrigger <em>Trigger</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Trigger</em>' reference.
	 * @see #getTrigger()
	 * @generated
	 */
	void setTrigger(Component value);

	/**
	 * Returns the value of the '<em><b>On Button Press</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>On Button Press</em>' attribute.
	 * @see #setOnButtonPress(boolean)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getStateTransition_OnButtonPress()
	 * @model
	 * @generated
	 */
	boolean isOnButtonPress();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.StateTransition#isOnButtonPress <em>On Button Press</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>On Button Press</em>' attribute.
	 * @see #isOnButtonPress()
	 * @generated
	 */
	void setOnButtonPress(boolean value);

} // StateTransition

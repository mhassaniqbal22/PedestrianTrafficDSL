/**
 */
package pedestriantrafficdsl.metamodel;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Traffic State</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.TrafficState#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.TrafficState#getOutputs <em>Outputs</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.TrafficState#isIsInitial <em>Is Initial</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.TrafficState#getDurationMs <em>Duration Ms</em>}</li>
 * </ul>
 *
 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getTrafficState()
 * @model
 * @generated
 */
public interface TrafficState extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Transitions</b></em>' containment reference list.
	 * The list contents are of type {@link pedestriantrafficdsl.metamodel.StateTransition}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transitions</em>' containment reference list.
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getTrafficState_Transitions()
	 * @model containment="true"
	 * @generated
	 */
	EList<StateTransition> getTransitions();

	/**
	 * Returns the value of the '<em><b>Outputs</b></em>' containment reference list.
	 * The list contents are of type {@link pedestriantrafficdsl.metamodel.SignalOutput}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Outputs</em>' containment reference list.
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getTrafficState_Outputs()
	 * @model containment="true"
	 * @generated
	 */
	EList<SignalOutput> getOutputs();

	/**
	 * Returns the value of the '<em><b>Is Initial</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Is Initial</em>' attribute.
	 * @see #setIsInitial(boolean)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getTrafficState_IsInitial()
	 * @model
	 * @generated
	 */
	boolean isIsInitial();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.TrafficState#isIsInitial <em>Is Initial</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is Initial</em>' attribute.
	 * @see #isIsInitial()
	 * @generated
	 */
	void setIsInitial(boolean value);

	/**
	 * Returns the value of the '<em><b>Duration Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Duration Ms</em>' attribute.
	 * @see #setDurationMs(int)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getTrafficState_DurationMs()
	 * @model
	 * @generated
	 */
	int getDurationMs();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.TrafficState#getDurationMs <em>Duration Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Duration Ms</em>' attribute.
	 * @see #getDurationMs()
	 * @generated
	 */
	void setDurationMs(int value);

} // TrafficState

/**
 */
package pedestriantrafficdsl.metamodel;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Signal Output</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.SignalOutput#getActuator <em>Actuator</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.SignalOutput#isValue <em>Value</em>}</li>
 * </ul>
 *
 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getSignalOutput()
 * @model
 * @generated
 */
public interface SignalOutput extends EObject {
	/**
	 * Returns the value of the '<em><b>Actuator</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Actuator</em>' reference.
	 * @see #setActuator(Component)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getSignalOutput_Actuator()
	 * @model
	 * @generated
	 */
	Component getActuator();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.SignalOutput#getActuator <em>Actuator</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Actuator</em>' reference.
	 * @see #getActuator()
	 * @generated
	 */
	void setActuator(Component value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(boolean)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getSignalOutput_Value()
	 * @model
	 * @generated
	 */
	boolean isValue();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.SignalOutput#isValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #isValue()
	 * @generated
	 */
	void setValue(boolean value);

} // SignalOutput

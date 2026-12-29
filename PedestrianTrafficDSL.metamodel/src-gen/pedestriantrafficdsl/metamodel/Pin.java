/**
 */
package pedestriantrafficdsl.metamodel;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Pin</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.Pin#getPinNr <em>Pin Nr</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.Pin#getType <em>Type</em>}</li>
 * </ul>
 *
 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getPin()
 * @model
 * @generated
 */
public interface Pin extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Pin Nr</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pin Nr</em>' attribute.
	 * @see #setPinNr(int)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getPin_PinNr()
	 * @model
	 * @generated
	 */
	int getPinNr();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.Pin#getPinNr <em>Pin Nr</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pin Nr</em>' attribute.
	 * @see #getPinNr()
	 * @generated
	 */
	void setPinNr(int value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link pedestriantrafficdsl.metamodel.PinType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see pedestriantrafficdsl.metamodel.PinType
	 * @see #setType(PinType)
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getPin_Type()
	 * @model
	 * @generated
	 */
	PinType getType();

	/**
	 * Sets the value of the '{@link pedestriantrafficdsl.metamodel.Pin#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see pedestriantrafficdsl.metamodel.PinType
	 * @see #getType()
	 * @generated
	 */
	void setType(PinType value);

} // Pin

/**
 */
package pedestriantrafficdsl.metamodel;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Pin Group</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.PinGroup#getPins <em>Pins</em>}</li>
 * </ul>
 *
 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getPinGroup()
 * @model
 * @generated
 */
public interface PinGroup extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Pins</b></em>' containment reference list.
	 * The list contents are of type {@link pedestriantrafficdsl.metamodel.Pin}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pins</em>' containment reference list.
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getPinGroup_Pins()
	 * @model containment="true"
	 * @generated
	 */
	EList<Pin> getPins();

} // PinGroup

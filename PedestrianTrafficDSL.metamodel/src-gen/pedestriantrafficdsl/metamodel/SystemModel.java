/**
 */
package pedestriantrafficdsl.metamodel;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>System Model</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.SystemModel#getSystemStructure <em>System Structure</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.SystemModel#getSystemBehavior <em>System Behavior</em>}</li>
 * </ul>
 *
 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getSystemModel()
 * @model
 * @generated
 */
public interface SystemModel extends NamedElement {
	/**
	 * Returns the value of the '<em><b>System Structure</b></em>' containment reference list.
	 * The list contents are of type {@link pedestriantrafficdsl.metamodel.SystemStructure}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>System Structure</em>' containment reference list.
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getSystemModel_SystemStructure()
	 * @model containment="true"
	 * @generated
	 */
	EList<SystemStructure> getSystemStructure();

	/**
	 * Returns the value of the '<em><b>System Behavior</b></em>' containment reference list.
	 * The list contents are of type {@link pedestriantrafficdsl.metamodel.SystemBehavior}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>System Behavior</em>' containment reference list.
	 * @see pedestriantrafficdsl.metamodel.MetamodelPackage#getSystemModel_SystemBehavior()
	 * @model containment="true"
	 * @generated
	 */
	EList<SystemBehavior> getSystemBehavior();

} // SystemModel

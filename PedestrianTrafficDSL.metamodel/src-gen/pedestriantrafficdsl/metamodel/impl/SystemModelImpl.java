/**
 */
package pedestriantrafficdsl.metamodel.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import pedestriantrafficdsl.metamodel.MetamodelPackage;
import pedestriantrafficdsl.metamodel.SystemBehavior;
import pedestriantrafficdsl.metamodel.SystemModel;
import pedestriantrafficdsl.metamodel.SystemStructure;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>System Model</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.SystemModelImpl#getSystemStructure <em>System Structure</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.SystemModelImpl#getSystemBehavior <em>System Behavior</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SystemModelImpl extends NamedElementImpl implements SystemModel {
	/**
	 * The cached value of the '{@link #getSystemStructure() <em>System Structure</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSystemStructure()
	 * @generated
	 * @ordered
	 */
	protected EList<SystemStructure> systemStructure;

	/**
	 * The cached value of the '{@link #getSystemBehavior() <em>System Behavior</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSystemBehavior()
	 * @generated
	 * @ordered
	 */
	protected EList<SystemBehavior> systemBehavior;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SystemModelImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MetamodelPackage.Literals.SYSTEM_MODEL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<SystemStructure> getSystemStructure() {
		if (systemStructure == null) {
			systemStructure = new EObjectContainmentEList<SystemStructure>(SystemStructure.class, this,
					MetamodelPackage.SYSTEM_MODEL__SYSTEM_STRUCTURE);
		}
		return systemStructure;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<SystemBehavior> getSystemBehavior() {
		if (systemBehavior == null) {
			systemBehavior = new EObjectContainmentEList<SystemBehavior>(SystemBehavior.class, this,
					MetamodelPackage.SYSTEM_MODEL__SYSTEM_BEHAVIOR);
		}
		return systemBehavior;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_STRUCTURE:
			return ((InternalEList<?>) getSystemStructure()).basicRemove(otherEnd, msgs);
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_BEHAVIOR:
			return ((InternalEList<?>) getSystemBehavior()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_STRUCTURE:
			return getSystemStructure();
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_BEHAVIOR:
			return getSystemBehavior();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_STRUCTURE:
			getSystemStructure().clear();
			getSystemStructure().addAll((Collection<? extends SystemStructure>) newValue);
			return;
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_BEHAVIOR:
			getSystemBehavior().clear();
			getSystemBehavior().addAll((Collection<? extends SystemBehavior>) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_STRUCTURE:
			getSystemStructure().clear();
			return;
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_BEHAVIOR:
			getSystemBehavior().clear();
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_STRUCTURE:
			return systemStructure != null && !systemStructure.isEmpty();
		case MetamodelPackage.SYSTEM_MODEL__SYSTEM_BEHAVIOR:
			return systemBehavior != null && !systemBehavior.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //SystemModelImpl

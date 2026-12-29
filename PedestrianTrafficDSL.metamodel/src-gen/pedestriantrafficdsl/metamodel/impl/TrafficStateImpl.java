/**
 */
package pedestriantrafficdsl.metamodel.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import pedestriantrafficdsl.metamodel.MetamodelPackage;
import pedestriantrafficdsl.metamodel.SignalOutput;
import pedestriantrafficdsl.metamodel.StateTransition;
import pedestriantrafficdsl.metamodel.TrafficState;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Traffic State</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.TrafficStateImpl#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.TrafficStateImpl#getOutputs <em>Outputs</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.TrafficStateImpl#isIsInitial <em>Is Initial</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.TrafficStateImpl#getDurationMs <em>Duration Ms</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TrafficStateImpl extends NamedElementImpl implements TrafficState {
	/**
	 * The cached value of the '{@link #getTransitions() <em>Transitions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransitions()
	 * @generated
	 * @ordered
	 */
	protected EList<StateTransition> transitions;

	/**
	 * The cached value of the '{@link #getOutputs() <em>Outputs</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOutputs()
	 * @generated
	 * @ordered
	 */
	protected EList<SignalOutput> outputs;

	/**
	 * The default value of the '{@link #isIsInitial() <em>Is Initial</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isIsInitial()
	 * @generated
	 * @ordered
	 */
	protected static final boolean IS_INITIAL_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isIsInitial() <em>Is Initial</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isIsInitial()
	 * @generated
	 * @ordered
	 */
	protected boolean isInitial = IS_INITIAL_EDEFAULT;

	/**
	 * The default value of the '{@link #getDurationMs() <em>Duration Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDurationMs()
	 * @generated
	 * @ordered
	 */
	protected static final int DURATION_MS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getDurationMs() <em>Duration Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDurationMs()
	 * @generated
	 * @ordered
	 */
	protected int durationMs = DURATION_MS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TrafficStateImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MetamodelPackage.Literals.TRAFFIC_STATE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<StateTransition> getTransitions() {
		if (transitions == null) {
			transitions = new EObjectContainmentEList<StateTransition>(StateTransition.class, this,
					MetamodelPackage.TRAFFIC_STATE__TRANSITIONS);
		}
		return transitions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<SignalOutput> getOutputs() {
		if (outputs == null) {
			outputs = new EObjectContainmentEList<SignalOutput>(SignalOutput.class, this,
					MetamodelPackage.TRAFFIC_STATE__OUTPUTS);
		}
		return outputs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isIsInitial() {
		return isInitial;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIsInitial(boolean newIsInitial) {
		boolean oldIsInitial = isInitial;
		isInitial = newIsInitial;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MetamodelPackage.TRAFFIC_STATE__IS_INITIAL,
					oldIsInitial, isInitial));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDurationMs() {
		return durationMs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDurationMs(int newDurationMs) {
		int oldDurationMs = durationMs;
		durationMs = newDurationMs;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MetamodelPackage.TRAFFIC_STATE__DURATION_MS,
					oldDurationMs, durationMs));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case MetamodelPackage.TRAFFIC_STATE__TRANSITIONS:
			return ((InternalEList<?>) getTransitions()).basicRemove(otherEnd, msgs);
		case MetamodelPackage.TRAFFIC_STATE__OUTPUTS:
			return ((InternalEList<?>) getOutputs()).basicRemove(otherEnd, msgs);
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
		case MetamodelPackage.TRAFFIC_STATE__TRANSITIONS:
			return getTransitions();
		case MetamodelPackage.TRAFFIC_STATE__OUTPUTS:
			return getOutputs();
		case MetamodelPackage.TRAFFIC_STATE__IS_INITIAL:
			return isIsInitial();
		case MetamodelPackage.TRAFFIC_STATE__DURATION_MS:
			return getDurationMs();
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
		case MetamodelPackage.TRAFFIC_STATE__TRANSITIONS:
			getTransitions().clear();
			getTransitions().addAll((Collection<? extends StateTransition>) newValue);
			return;
		case MetamodelPackage.TRAFFIC_STATE__OUTPUTS:
			getOutputs().clear();
			getOutputs().addAll((Collection<? extends SignalOutput>) newValue);
			return;
		case MetamodelPackage.TRAFFIC_STATE__IS_INITIAL:
			setIsInitial((Boolean) newValue);
			return;
		case MetamodelPackage.TRAFFIC_STATE__DURATION_MS:
			setDurationMs((Integer) newValue);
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
		case MetamodelPackage.TRAFFIC_STATE__TRANSITIONS:
			getTransitions().clear();
			return;
		case MetamodelPackage.TRAFFIC_STATE__OUTPUTS:
			getOutputs().clear();
			return;
		case MetamodelPackage.TRAFFIC_STATE__IS_INITIAL:
			setIsInitial(IS_INITIAL_EDEFAULT);
			return;
		case MetamodelPackage.TRAFFIC_STATE__DURATION_MS:
			setDurationMs(DURATION_MS_EDEFAULT);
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
		case MetamodelPackage.TRAFFIC_STATE__TRANSITIONS:
			return transitions != null && !transitions.isEmpty();
		case MetamodelPackage.TRAFFIC_STATE__OUTPUTS:
			return outputs != null && !outputs.isEmpty();
		case MetamodelPackage.TRAFFIC_STATE__IS_INITIAL:
			return isInitial != IS_INITIAL_EDEFAULT;
		case MetamodelPackage.TRAFFIC_STATE__DURATION_MS:
			return durationMs != DURATION_MS_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (isInitial: ");
		result.append(isInitial);
		result.append(", durationMs: ");
		result.append(durationMs);
		result.append(')');
		return result.toString();
	}

} //TrafficStateImpl

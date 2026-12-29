/**
 */
package pedestriantrafficdsl.metamodel.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import pedestriantrafficdsl.metamodel.Component;
import pedestriantrafficdsl.metamodel.MetamodelPackage;
import pedestriantrafficdsl.metamodel.StateTransition;
import pedestriantrafficdsl.metamodel.TrafficState;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>State Transition</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.StateTransitionImpl#getTarget <em>Target</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.StateTransitionImpl#getTrigger <em>Trigger</em>}</li>
 *   <li>{@link pedestriantrafficdsl.metamodel.impl.StateTransitionImpl#isOnButtonPress <em>On Button Press</em>}</li>
 * </ul>
 *
 * @generated
 */
public class StateTransitionImpl extends MinimalEObjectImpl.Container implements StateTransition {
	/**
	 * The cached value of the '{@link #getTarget() <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTarget()
	 * @generated
	 * @ordered
	 */
	protected TrafficState target;

	/**
	 * The cached value of the '{@link #getTrigger() <em>Trigger</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrigger()
	 * @generated
	 * @ordered
	 */
	protected Component trigger;

	/**
	 * The default value of the '{@link #isOnButtonPress() <em>On Button Press</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isOnButtonPress()
	 * @generated
	 * @ordered
	 */
	protected static final boolean ON_BUTTON_PRESS_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isOnButtonPress() <em>On Button Press</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isOnButtonPress()
	 * @generated
	 * @ordered
	 */
	protected boolean onButtonPress = ON_BUTTON_PRESS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected StateTransitionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MetamodelPackage.Literals.STATE_TRANSITION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TrafficState getTarget() {
		if (target != null && target.eIsProxy()) {
			InternalEObject oldTarget = (InternalEObject) target;
			target = (TrafficState) eResolveProxy(oldTarget);
			if (target != oldTarget) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, MetamodelPackage.STATE_TRANSITION__TARGET,
							oldTarget, target));
			}
		}
		return target;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TrafficState basicGetTarget() {
		return target;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTarget(TrafficState newTarget) {
		TrafficState oldTarget = target;
		target = newTarget;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MetamodelPackage.STATE_TRANSITION__TARGET, oldTarget,
					target));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Component getTrigger() {
		if (trigger != null && trigger.eIsProxy()) {
			InternalEObject oldTrigger = (InternalEObject) trigger;
			trigger = (Component) eResolveProxy(oldTrigger);
			if (trigger != oldTrigger) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE,
							MetamodelPackage.STATE_TRANSITION__TRIGGER, oldTrigger, trigger));
			}
		}
		return trigger;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Component basicGetTrigger() {
		return trigger;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTrigger(Component newTrigger) {
		Component oldTrigger = trigger;
		trigger = newTrigger;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MetamodelPackage.STATE_TRANSITION__TRIGGER,
					oldTrigger, trigger));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isOnButtonPress() {
		return onButtonPress;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOnButtonPress(boolean newOnButtonPress) {
		boolean oldOnButtonPress = onButtonPress;
		onButtonPress = newOnButtonPress;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MetamodelPackage.STATE_TRANSITION__ON_BUTTON_PRESS,
					oldOnButtonPress, onButtonPress));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case MetamodelPackage.STATE_TRANSITION__TARGET:
			if (resolve)
				return getTarget();
			return basicGetTarget();
		case MetamodelPackage.STATE_TRANSITION__TRIGGER:
			if (resolve)
				return getTrigger();
			return basicGetTrigger();
		case MetamodelPackage.STATE_TRANSITION__ON_BUTTON_PRESS:
			return isOnButtonPress();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case MetamodelPackage.STATE_TRANSITION__TARGET:
			setTarget((TrafficState) newValue);
			return;
		case MetamodelPackage.STATE_TRANSITION__TRIGGER:
			setTrigger((Component) newValue);
			return;
		case MetamodelPackage.STATE_TRANSITION__ON_BUTTON_PRESS:
			setOnButtonPress((Boolean) newValue);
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
		case MetamodelPackage.STATE_TRANSITION__TARGET:
			setTarget((TrafficState) null);
			return;
		case MetamodelPackage.STATE_TRANSITION__TRIGGER:
			setTrigger((Component) null);
			return;
		case MetamodelPackage.STATE_TRANSITION__ON_BUTTON_PRESS:
			setOnButtonPress(ON_BUTTON_PRESS_EDEFAULT);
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
		case MetamodelPackage.STATE_TRANSITION__TARGET:
			return target != null;
		case MetamodelPackage.STATE_TRANSITION__TRIGGER:
			return trigger != null;
		case MetamodelPackage.STATE_TRANSITION__ON_BUTTON_PRESS:
			return onButtonPress != ON_BUTTON_PRESS_EDEFAULT;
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
		result.append(" (onButtonPress: ");
		result.append(onButtonPress);
		result.append(')');
		return result.toString();
	}

} //StateTransitionImpl

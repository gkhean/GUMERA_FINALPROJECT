# GUMERA_FINALPROJECT
# Maximum Power Transfer Theorem Simulator
AI-Assistance Disclosure

ChatGPT was used as an AI assistance tool during the development of this project.

- Assistance in drafting and improving the default and parameterized constructors, getters, setters, and calculation methods in `MaximumPowerTransfer.java`.
- Assistance in implementing input validation, including checking for non-numeric, negative, zero, NaN, and infinite values.
- Assistance in organizing the parametric sweep using arrays and loops to calculate load resistance, current, voltage, power, and power transfer percentage.
- Assistance in organizing user input, displaying engineering results, and formatting the console output in `Finals.java`.
- Assistance in improving constructor validation by checking all input values before assigning them to the private attributes.

The final code was reviewed, tested, and understood to ensure that the implementation follows the required engineering formulas and OOP principles.

## Formulas Used

**1. Load Current**

I = Vth / (Rth + RL)

**2. Load Voltage**

VL = I × RL

**3. Load Power**

PL = I² × RL

**4. Theoretical Maximum Power**

Pmax = Vth² / (4 × Rth)

**5. Power Transfer Percentage**

Power Transfer (%) = (PL / Pmax) × 100

**6. Maximum Power Transfer Condition**

RL = Rth

Where:

- Vth = Thevenin Voltage (Volts)
- Rth = Thevenin Resistance (Ohms)
- RL = Load Resistance (Ohms)
- I = Load Current (Amperes)
- VL = Load Voltage (Volts)
- PL = Load Power (Watts)
- Pmax = Theoretical Maximum Power (Watts)

 Formula Verification

The formulas were checked using the Maximum Power Transfer Theorem and manual calculations.

For verification, the following sample values were used:

- Thevenin Voltage (Vth) = 12 V
- Thevenin Resistance (Rth) = 6 Ω
- Load Resistance (RL) = 6 Ω

 Step 1: Calculate the Load Current

I = Vth / (Rth + RL)
I = 12 / (6 + 6)
I = 12 / 12
I = 1 A

Step2: Calculate the Load Voltage

VL = I × RL
VL = 1 × 6
VL = 6 V

 Step 3: Calculate the Load Power

PL = I² × RL
PL = 1² × 6
PL = 6 W

Step 4: Calculate the Theoretical Maximum Power

Pmax = Vth² / (4 × Rth)
Pmax = 12² / (4 × 6)
Pmax = 144 / 24
Pmax = 6 W

Step 5: Calculate the Power Transfer Percentage

Power Transfer (%) = (PL / Pmax) × 100
= (6 / 6) × 100
Power Transfer = 100%

Verification Result
The calculated load power is 6 W, which is equal to the theoretical maximum power of 6 W. The power transfer percentage is 100%.
Since the load resistance (RL) is equal to the Thevenin resistance (Rth), the result agrees with the Maximum Power Transfer Theorem.
The parametric sweep was also used to compare power values at eight different load resistance values. The results demonstrate that the highest load power occurs when the load resistance equals the Thevenin resistance.


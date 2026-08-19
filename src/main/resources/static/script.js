// =====================================================
// API
// =====================================================

const EMPLOYEE_API = "/api/employees";
const DEPARTMENT_API = "/api/departments";

let allEmployees = [];
let allDepartments = [];


// =====================================================
// PAGE LOAD
// =====================================================

document.addEventListener("DOMContentLoaded", () => {

    loadEmployees();
    loadDepartmentsForFilter();

});


// =====================================================
// GET ALL EMPLOYEES
// =====================================================

async function loadEmployees() {

    try {

        const response =
            await fetch(EMPLOYEE_API);

        if (!response.ok) {

            throw new Error(
                "Failed to load employees"
            );
        }

        allEmployees =
            await response.json();

        displayEmployees(allEmployees);

        updateStatistics(allEmployees);

    } catch (error) {

        console.error(
            "Employee loading error:",
            error
        );

        showToast(
            "Unable to connect to backend"
        );
    }
}


// =====================================================
// DISPLAY EMPLOYEES
// =====================================================

function displayEmployees(employees) {

    const tableBody =
        document.getElementById(
            "employeeTableBody"
        );

    const emptyState =
        document.getElementById(
            "emptyState"
        );


    tableBody.innerHTML = "";


    if (employees.length === 0) {

        emptyState.style.display =
            "block";

        return;
    }


    emptyState.style.display =
        "none";


    employees.forEach(employee => {

        const row =
            document.createElement("tr");


        row.innerHTML = `

            <td>
                ${employee.id}
            </td>

            <td>
                <span class="employee-name">
                    ${employee.name}
                </span>
            </td>

            <td>
                <span class="employee-email">
                    ${employee.email}
                </span>
            </td>

            <td>
                <span class="department-badge">
                    ${employee.department || "N/A"}
                </span>
            </td>

            <td>
                <span class="salary">
                    ₹${Number(employee.salary)
            .toLocaleString("en-IN")}
                </span>
            </td>

            <td>

                <div class="action-buttons">

                    <button
                        class="action-btn"
                        onclick="editEmployee(${employee.id})">

                        ✎

                    </button>

                    <button
                        class="action-btn delete-btn"
                        onclick="deleteEmployee(${employee.id})">

                        🗑

                    </button>

                </div>

            </td>

        `;


        tableBody.appendChild(row);

    });
}


// =====================================================
// DASHBOARD STATISTICS
// =====================================================

function updateStatistics(employees) {

    const employeeCount =
        document.getElementById(
            "employeeCount"
        );

    const averageSalary =
        document.getElementById(
            "averageSalary"
        );

    const highestSalary =
        document.getElementById(
            "highestSalary"
        );


    // Total employees

    employeeCount.textContent =
        employees.length;


    // No employees

    if (employees.length === 0) {

        averageSalary.textContent =
            "₹0";

        highestSalary.textContent =
            "₹0";

        return;
    }


    // Total salary

    const totalSalary =
        employees.reduce(
            (total, employee) =>
                total +
                Number(employee.salary),
            0
        );


    // Average salary

    const average =
        totalSalary /
        employees.length;


    averageSalary.textContent =
        "₹" +
        Math.round(average)
            .toLocaleString("en-IN");


    // Highest salary

    const highest =
        Math.max(
            ...employees.map(
                employee =>
                    Number(employee.salary)
            )
        );


    highestSalary.textContent =
        "₹" +
        highest.toLocaleString("en-IN");
}


// =====================================================
// LOAD DEPARTMENTS
// =====================================================

async function loadDepartmentsForFilter() {

    try {

        const response =
            await fetch(
                DEPARTMENT_API
            );


        if (!response.ok) {

            throw new Error(
                "Failed to load departments"
            );
        }


        const departments =
            await response.json();


        // Store globally

        allDepartments =
            departments;


        // Update dashboard count

        updateDepartmentCount(
            departments
        );


        // Get filter

        const filter =
            document.getElementById(
                "departmentFilter"
            );


        filter.innerHTML = `
            <option value="">
                All Departments
            </option>
        `;


        // Add departments

        departments.forEach(
            department => {

                const option =
                    document.createElement(
                        "option"
                    );


                option.value =
                    department.name;

                option.textContent =
                    department.name;


                filter.appendChild(
                    option
                );

            }
        );


    } catch (error) {

        console.error(
            "Department loading error:",
            error
        );

        showToast(
            "Unable to load departments"
        );
    }
}


// =====================================================
// UPDATE DEPARTMENT COUNT
// =====================================================

function updateDepartmentCount(
    departments
) {

    const departmentCount =
        document.getElementById(
            "departmentCount"
        );


    departmentCount.textContent =
        departments.length;
}


// =====================================================
// SEARCH EVENT
// =====================================================

document.getElementById(
    "searchInput"
).addEventListener(
    "input",
    applyFilters
);


// =====================================================
// DEPARTMENT FILTER EVENT
// =====================================================

document.getElementById(
    "departmentFilter"
).addEventListener(
    "change",
    applyFilters
);


// =====================================================
// SORT EVENT
// =====================================================

document.getElementById(
    "sortSelect"
).addEventListener(
    "change",
    applyFilters
);


// =====================================================
// APPLY SEARCH + FILTER + SORT
// =====================================================

function applyFilters() {

    // -------------------------------------------------
    // Search text
    // -------------------------------------------------

    const searchText =
        document.getElementById(
            "searchInput"
        ).value
            .toLowerCase()
            .trim();


    // -------------------------------------------------
    // Selected department
    // -------------------------------------------------

    const selectedDepartment =
        document.getElementById(
            "departmentFilter"
        ).value
            .toLowerCase()
            .trim();


    // -------------------------------------------------
    // Sort option
    // -------------------------------------------------

    const sortValue =
        document.getElementById(
            "sortSelect"
        ).value;


    // -------------------------------------------------
    // Copy all employees
    // -------------------------------------------------

    let filteredEmployees =
        [...allEmployees];


    // =================================================
    // SEARCH
    // =================================================

    if (searchText !== "") {

        filteredEmployees =
            filteredEmployees.filter(
                employee => {

                    const employeeName =
                        employee.name
                            ? employee.name
                                .toLowerCase()
                                .trim()
                            : "";


                    const employeeEmail =
                        employee.email
                            ? employee.email
                                .toLowerCase()
                                .trim()
                            : "";


                    return (
                        employeeName.includes(
                            searchText
                        )
                        ||
                        employeeEmail.includes(
                            searchText
                        )
                    );

                }
            );
    }


    // =================================================
    // DEPARTMENT FILTER
    // =================================================

    if (selectedDepartment !== "") {

        filteredEmployees =
            filteredEmployees.filter(
                employee => {

                    const employeeDepartment =
                        employee.department
                            ? employee.department
                                .toString()
                                .toLowerCase()
                                .trim()
                            : "";


                    return (
                        employeeDepartment ===
                        selectedDepartment
                    );

                }
            );
    }


    // =================================================
    // SORT: SALARY LOW → HIGH
    // =================================================

    if (sortValue === "salary-asc") {

        filteredEmployees.sort(
            (a, b) =>
                Number(a.salary) -
                Number(b.salary)
        );
    }


    // =================================================
    // SORT: SALARY HIGH → LOW
    // =================================================

    if (sortValue === "salary-desc") {

        filteredEmployees.sort(
            (a, b) =>
                Number(b.salary) -
                Number(a.salary)
        );
    }


    // =================================================
    // SORT: NAME A → Z
    // =================================================

    if (sortValue === "name") {

        filteredEmployees.sort(
            (a, b) =>
                a.name.localeCompare(
                    b.name
                )
        );
    }


    // =================================================
    // DISPLAY RESULT
    // =================================================

    displayEmployees(
        filteredEmployees
    );
}


// =====================================================
// OPEN ADD EMPLOYEE MODAL
// =====================================================

function openEmployeeModal() {

    const modal =
        document.getElementById(
            "employeeModal"
        );

    const form =
        document.getElementById(
            "employeeForm"
        );


    // Reset form

    form.reset();


    // Clear ID

    document.getElementById(
        "employeeId"
    ).value = "";


    // Modal title

    document.getElementById(
        "modalTitle"
    ).textContent =
        "Add Employee";


    // Load departments

    loadDepartments();


    // Show modal

    modal.classList.add(
        "show"
    );
}


// =====================================================
// CLOSE MODAL
// =====================================================

function closeEmployeeModal() {

    document.getElementById(
        "employeeModal"
    ).classList.remove(
        "show"
    );
}


// =====================================================
// LOAD DEPARTMENTS FOR EMPLOYEE FORM
// =====================================================

async function loadDepartments() {

    try {

        const response =
            await fetch(
                DEPARTMENT_API
            );


        if (!response.ok) {

            throw new Error(
                "Failed to load departments"
            );
        }


        const departments =
            await response.json();


        populateDepartmentDropdown(
            departments
        );


    } catch (error) {

        console.error(
            "Department error:",
            error
        );

        showToast(
            "Unable to load departments"
        );
    }
}


// =====================================================
// POPULATE DEPARTMENT DROPDOWN
// =====================================================

function populateDepartmentDropdown(
    departments
) {

    const select =
        document.getElementById(
            "department"
        );


    select.innerHTML = `
        <option value="">
            Select Department
        </option>
    `;


    departments.forEach(
        department => {

            const option =
                document.createElement(
                    "option"
                );


            option.value =
                department.name;

            option.textContent =
                department.name;


            select.appendChild(
                option
            );

        }
    );
}


// =====================================================
// CREATE / UPDATE EMPLOYEE
// =====================================================

document.getElementById(
    "employeeForm"
).addEventListener(
    "submit",
    async function(event) {

        event.preventDefault();


        // Employee ID

        const employeeId =
            document.getElementById(
                "employeeId"
            ).value;


        // Employee object

        const employee = {

            name:
                document.getElementById(
                    "name"
                ).value.trim(),

            email:
                document.getElementById(
                    "email"
                ).value.trim(),

            department:
            document.getElementById(
                "department"
            ).value,

            salary:
                Number(
                    document.getElementById(
                        "salary"
                    ).value
                )

        };


        try {

            // URL

            const url =
                employeeId
                    ? `${EMPLOYEE_API}/${employeeId}`
                    : EMPLOYEE_API;


            // HTTP method

            const method =
                employeeId
                    ? "PUT"
                    : "POST";


            // Send request

            const response =
                await fetch(
                    url,
                    {

                        method: method,

                        headers: {

                            "Content-Type":
                                "application/json"

                        },

                        body:
                            JSON.stringify(
                                employee
                            )

                    }
                );


            // Read response

            const data =
                await response.json();


            // Check error

            if (!response.ok) {

                throw new Error(
                    data.message ||
                    "Failed to save employee"
                );
            }


            // Close modal

            closeEmployeeModal();


            // Reload employees

            await loadEmployees();


            // Success message

            showToast(
                employeeId
                    ? "Employee updated successfully"
                    : "Employee added successfully"
            );


        } catch (error) {

            console.error(
                "Save error:",
                error
            );

            showToast(
                error.message
            );
        }

    }
);


// =====================================================
// EDIT EMPLOYEE
// =====================================================

async function editEmployee(id) {

    try {

        const response =
            await fetch(
                `${EMPLOYEE_API}/${id}`
            );


        if (!response.ok) {

            throw new Error(
                "Unable to load employee"
            );
        }


        const employee =
            await response.json();


        // Modal title

        document.getElementById(
            "modalTitle"
        ).textContent =
            "Edit Employee";


        // ID

        document.getElementById(
            "employeeId"
        ).value =
            employee.id;


        // Name

        document.getElementById(
            "name"
        ).value =
            employee.name;


        // Email

        document.getElementById(
            "email"
        ).value =
            employee.email;


        // Salary

        document.getElementById(
            "salary"
        ).value =
            employee.salary;


        // Load departments

        await loadDepartments();


        // Current department

        document.getElementById(
            "department"
        ).value =
            employee.department;


        // Show modal

        document.getElementById(
            "employeeModal"
        ).classList.add(
            "show"
        );


    } catch (error) {

        console.error(
            "Edit error:",
            error
        );

        showToast(
            error.message
        );
    }
}


// =====================================================
// DELETE EMPLOYEE
// =====================================================

async function deleteEmployee(id) {

    const confirmed =
        confirm(
            "Are you sure you want to delete this employee?"
        );


    if (!confirmed) {

        return;
    }


    try {

        const response =
            await fetch(
                `${EMPLOYEE_API}/${id}`,
                {
                    method: "DELETE"
                }
            );


        if (!response.ok) {

            let message =
                "Failed to delete employee";


            try {

                const data =
                    await response.json();

                message =
                    data.message ||
                    message;

            } catch (error) {

                // DELETE may return empty response

            }


            throw new Error(
                message
            );
        }


        // Reload employees

        await loadEmployees();


        // Success

        showToast(
            "Employee deleted successfully"
        );


    } catch (error) {

        console.error(
            "Delete error:",
            error
        );

        showToast(
            error.message
        );
    }
}


// =====================================================
// TOAST
// =====================================================

function showToast(message) {

    const toast =
        document.getElementById(
            "toast"
        );

    const toastMessage =
        document.getElementById(
            "toastMessage"
        );


    toastMessage.textContent =
        message;


    toast.classList.add(
        "show"
    );


    setTimeout(() => {

        toast.classList.remove(
            "show"
        );

    }, 3000);
}
import axios from "axios";

const BASE_URL = "http://localhost:8080/api/employees";

class EmployeeService {

    addEmployee(employee) {
        return axios.post(BASE_URL, employee);
    }

    getAllEmployees() {
        return axios.get(BASE_URL);
    }

}

export default new EmployeeService();
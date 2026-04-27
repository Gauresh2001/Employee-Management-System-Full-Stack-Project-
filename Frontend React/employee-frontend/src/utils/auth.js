export function login(username, password) {

  if (
    username === "admin" &&
    password === "admin"
  ) {

    localStorage.setItem(
      "auth",
      "true"
    );

    return true;

  }

  return false;

}
import { useEffect, useState} from "react";

function App() {
  const [users, setUsers] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/user/profile")
        .then(response => response.json())
        .then(data => {
          console.log(data);
          setUsers(data);
        })
        .catch(error => {
          console.error(error);
        });
  }, []);

  return (
      <div>
        <h1>Kullanici Listesi</h1>

        {users.map(user => (
            <div key={user.id}>
              <p>ID: {user.id}</p>
              <p>Username: {user.username}</p>
              <p>Email: {user.email}</p>
              <hr />
            </div>
        ))}
      </div>
  );
}

export default App;
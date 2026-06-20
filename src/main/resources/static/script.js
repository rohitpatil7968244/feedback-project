fetch('/api/feedback/all')
    .then(response => response.json())
    .then(data => {
        let table = document.getElementById("data");

        data.forEach(item => {
            let row = `<tr>
    <td>${item.id}</td>
    <td>${item.name}</td>
    <td>${item.city}</td>
    <td>${item.email}</td>
    <td>${item.age}</td>
    <td>${item.feedback}</td>
    <td>
        <button onclick="deleteData(${item.id})">Delete</button>
        <button onclick="editData(${item.id}, '${item.name}', '${item.city}', '${item.email}', ${item.age}, '${item.feedback}')">Edit</button>
    </td>
</tr>`;

            table.innerHTML += row;
        });
    })
    .catch(error => {
        console.error("Error:", error);
    });
function deleteData(id) {
    fetch(`/api/feedback/${id}`, {
        method: "DELETE"
    })
        .then(() => {
            alert("Deleted");
            location.reload();
        });
}
function editData(id, name, city, email, age, feedback) {

    let newName = prompt("Edit Name", name);
    let newCity = prompt("Edit City", city);
    let newEmail = prompt("Edit Email", email);
    let newAge = prompt("Edit Age", age);
    let newFeedback = prompt("Edit Feedback", feedback);

    let updated = {
        name: newName,
        city: newCity,
        email: newEmail,
        age: newAge,
        feedback: newFeedback
    };

    fetch(`/api/feedback/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(updated)
    })
        .then(() => {
            alert("Updated");
            location.reload();
        });
}
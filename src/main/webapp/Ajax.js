$(document).ready(function() {

	fetchStudent();
	$("#modalbtn").click(function() {
		$("#formid")[0].reset(); 
        $("#exampleModalLabel").text("Student Form");
        $("#savebtn").text("Save");
		$("#exampleModal").modal('show');
	});

	$("#savebtn").click(function() {

    var isUpdate = $("#sid").val() !== "";
    var action = isUpdate ? 'update' : 'add';
    
		$.ajax({
			url: 'StudentController',
			type: 'POST',
			data: $("#formid").serialize() + "&action="+action,
			dataType: 'json',
			success: function(response) {
				alert(response.message);
				$("#exampleModal").modal('hide');
				fetchStudent();

			},
			error: function() {
				alert("Error");
			}

		});
	});

	$("#str").keyup(function() {
		var data = $("#str").val();
		$.ajax({
			url: 'StudentController',
			type: 'POST',
			data: {action:"search",str:data},
			dataType: 'json',
			success: function(response) {
				var row="";
				$.each(response,function(index,item){
				row+="<tr>";
				row+="<td>"+item.sid+"</td>";
				row+="<td>"+item.sname+"</td>";
				row+="<td>"+item.scourse+"</td>";
				row+="<td>"+item.sfees+"</td>";
                row += "<td>";
                row += "<button class='btn btn-sm btn-warning mr-1' onclick='editStudent(" + item.sid + ",\"" + item.sname + "\",\"" + item.scourse + "\"," + item.sfees + ")'>Edit</button>";
                row += "<button class='btn btn-sm btn-danger' onclick='deleteStudent(" + item.sid + ")'>Delete</button>";
                row += "</td>";
				row+="</tr>";	
				})
				$("#studentdata").html(row);

			},
			error: function() {
				alert("Error");
			}
		})
	})

function fetchStudent(){
	$.ajax({
			url: 'StudentController',
			type: 'GET',
			data: {action:"list"},
			dataType: 'json',
			cache: false, 
			success: function(response) {
				var row="";
				$.each(response,function(index,item){
				row+="<tr>";
				row+="<td>"+item.sid+"</td>";
				row+="<td>"+item.sname+"</td>";
				row+="<td>"+item.scourse+"</td>";
				row+="<td>"+item.sfees+"</td>";
				row += "<td>";
                    row += "<button class='btn btn-sm btn-warning mr-1' onclick='editStudent(" + item.sid + ",\"" + item.sname + "\",\"" + item.scourse + "\"," + item.sfees + ")'>Edit</button>";
                    row += "<button class='btn btn-sm btn-danger' onclick='deleteStudent(" + item.sid + ")'>Delete</button>";
                    row += "</td>";
				row+="</tr>";	
				})
				$("#studentdata").html(row);

			},
			error: function() {
				alert("Error");
			}
		})
}


});


function editStudent(sid, sname, scourse, sfees) {
    $("#exampleModalLabel").text("Update Student");
    $("#savebtn").text("Update");
    $("#sid").val(sid);
    $("#sname").val(sname);
    $("#scourse").val(scourse);
    $("#sfees").val(sfees);
    $("#exampleModal").modal('show');
}





function deleteStudent(sid) {
    if(confirm("Are you sure you want to delete this student?")) {
        $.ajax({
            url: 'StudentController',
            type: 'POST',
            data: {action: "delete", sid: sid},
            dataType: 'json',
            success: function(response) {
                alert(response.message);
                fetchStudent();
            },
            error: function() {
                alert("Error deleting student");
            }
        });
    }
    }






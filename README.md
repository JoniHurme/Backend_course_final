# Backend Course Final Assignment


This is the final assignment on a Backend course. The backend is build on Java Spring and the database is SQLite. To run this application for yourself you will need one of the following:
- Java and Maven installed on your machine
- IDE like InelliJ IDEA that can run Java applications
- Docker or Podman

Docker/podman installation is the most straight forward one. Download the repo to your machine and run `docker compose up` or `podman compose up`. Make sure port 8080 is available and you can poke the endpoints as much as you like.

InelliJ IDEA approach is quite similar as you download the repo and then press something like run, and you should be good to go.

Local install should not be too difficult either. Again download the repo to a location of your choosing and run `mvn package` and after it is done run `mvn /target/loppu-0.0.1-SNAPSHOT.jar`

# Usage
After you have the backend running you can poke the endpoints with whichever method you like. Be it curl in terminal or postman or something else. The endpoints and their requirements are listed below.

## Anturit endpoint
### `/api/anturit`
The basic endpoint for anturis is `/api/anturit`. Sending a GET request to it returns all anturis with their block, name and status. A POST request can not be sent to this endpoint.

#### GET
To get all anturi with a specific status send a GET request to `/{status}` where the `{status}` is either true or false depending on what you want.

To get 10 latest temperature records from a specific anturi the endpoint is `/{id}/temperatures` where the id is the anturi id you want the records from. To get the latest temperature record is `/{id}/temp`. Both come with the timestamp of the temperature record.

To get all temperature records from a specifi anturi you need to send a GET request to `/{id}/range`. This is by far the trickiest endpoint. The is once again the id of the anturi you want to pull data from. It has two query parameters start date and the end date. Both dates are in the following format: `YYYY-MM-DDTHH:MM:SE:MS`. So first it is year, month, date and after the `T` it is hours, minutes, seconds and milliseconds. Milliseconds can be left out if you so choose but the other fields must be included.

Example request: `curl http://localhost:8080/api/anturit/2/range?start=2026-12-03T01:00:00&end=2026-12-05T01:00:00`


#### POST
To flip the status of one anturi you need to send a POST request to `/{id}/status` where the id is the id of the anturi you want the status to be flipped.


## Blocks endpoint
### `/api/blocks`
The basic endpoint for blocks is `/api/blocks` and sending a GET request to it should return all blocks with their anturis. A POST request creates a new block. To create a new block you need to include a JSON body in request like this: `{"name": "{BLOCKNAME}}"` where BLOCKNAME is the block name you want.

#### GET
To list all anturis with their latest temperature readings from specific block you need to post a GET request to `{id}/anturit` where the id is the id of the block you want the data from.

#### POST
To create a new anturi you need to send a POST request to `{id}/create/anturi` where the id is the block id you want to create the anturi to and the JSON body is an empty array like this `{}`.

To move an existing anturi to another block the endpoint is `/{id}/add/anturi` where the id is the block where you want to move the anturi to. And the JSON body should hold the anturi id.

## Temp endpoint
### `/api/temp`
The basic endpoint for temperatures is `/api/temp`. Sending a GET request 
Sending a POST request to this endpoint generates a temperature record to a specified anturi. You need to send a JSON body with the anturiID and temperature. It looks like this `{"anturiID": {id}, "temperature": {FLOAT VALUE}}`. IMPORTANT to note is that if the anturi you want to post the data to is in false state it will return 400 Bad Request.

#### DELETE
To delete a temperature record post a DELETE request to `{id}` where the id is the id of the temperature record.
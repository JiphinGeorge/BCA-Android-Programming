import 'package:flutter/material.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatefulWidget {
  const MyApp({super.key});

  @override
  State<MyApp> createState() => _MyAppState();
}

class _MyAppState extends State<MyApp> {
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      home: Scaffold(
        backgroundColor: Colors.black87,
        appBar: AppBar(
          backgroundColor: Colors.transparent,
          actions: [
            CircleAvatar(
              backgroundImage: NetworkImage(
                  "data:image/jpeg;base64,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"),
            )
          ],
        ),
        body: Column(
          children: [
            Text(
              'Google',
              style: TextStyle(color: Colors.white, fontSize: 35),
            ),
            Padding(
              padding: const EdgeInsets.symmetric(horizontal: 40, vertical: 20),
              child: TextField(
                  decoration: InputDecoration(
                      hintText: "Type To Enter",
                      label: Text(
                        'Search',
                        style: TextStyle(color: Colors.white, fontSize: 20),
                      ),
                      enabledBorder: OutlineInputBorder(
                          borderSide: BorderSide(color: Colors.white),
                          borderRadius: BorderRadius.circular(50)))),
            ),
            Row(
              mainAxisAlignment: MainAxisAlignment.center,
              children: [
                Container(
                  width: 200,
                  height: 50,
                  child: TextButton(
                    style: ButtonStyle(),
                    onPressed: (() {}),
                    child: Row(
                      children: [
                        Icon(Icons.image_search),
                        Text(
                          'Search photo',
                          style: TextStyle(fontSize: 18),
                        ),
                      ],
                    ),
                  ),
                ),
                SizedBox(
                  width: 20,
                ),
                Container(
                  width: 200,
                  height: 50,
                  child: TextButton(
                    onPressed: (() {}),
                    child: Row(
                      children: [
                        Icon(Icons.language),
                        Text('Translate Text'),
                      ],
                    ),
                    style: ButtonStyle(
                      padding: MaterialStateProperty.all(
                          EdgeInsets.fromLTRB(0, 0, 20, 0)),
                    ),
                  ),
                )
              ],
            ),
            Container(
              child: Column(
                children: [
                  Row(),
                  Row(),
                  Row(),
                ],
              ),
            )
          ],
        ),
      ),
    );
  }
}

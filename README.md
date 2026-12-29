# toposoid-common
This is a common library used by toposoid developer in Toposoid projects.
Toposoid is a knowledge base construction platform.(see [Toposoid　Root Project](https://github.com/toposoid/toposoid.git))

[![.github/workflows/action-main.yml](https://github.com/toposoid/toposoid-common/actions/workflows/action-main.yml/badge.svg)](https://github.com/toposoid/toposoid-common/actions/workflows/action-main.yml)

## Requirements
- Scala version 3.3.6,   
- Sbt version 1.9.0

## Setup
The Akka dependencies are available from Akka’s secure library repository. 
To access them you need to use a secure, tokenized URL as specified at https://account.akka.io/token.
Set the obtained token to the environment variable TOPOSOID_AKKA_TOKEN
sbt publishLocal

## Usage
```scala
import com.ideal.linked.toposoid.common._
```
## Note

## License
This program is offered under a commercial and under the AGPL license.
For commercial licensing, contact us at https://toposoid.com/contact.  For AGPL licensing, see below.

AGPL licensing:
This program is free software: you can redistribute it and/or modify
it under the terms of the GNU Affero General Public License as published by
the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU Affero General Public License for more details.

You should have received a copy of the GNU Affero General Public License
along with this program.  If not, see <https://www.gnu.org/licenses/>.


## Author
* Makoto Kubodera([Linked Ideal LLC.](https://linked-ideal.com/))

Thank you!
